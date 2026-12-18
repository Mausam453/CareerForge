package com.careerforge.service;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.PracticeAttempt;
import com.careerforge.model.PracticeQuestion;
import com.careerforge.model.QuestionOption;
import com.careerforge.repository.PracticeDAO;

import java.sql.Connection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PracticeService {
    private final PracticeDAO practiceDAO = new PracticeDAO();

    public List<PracticeQuestion> getQuestions(String categorySlug, String topic, Integer companyId, String difficulty, int limit) {
        return practiceDAO.getQuestions(categorySlug, topic, companyId, difficulty, limit);
    }

    public Map<String, Object> submitQuiz(int userId, String categorySlug, List<Map<String, Object>> answers) {
        Map<String, Object> resp = new HashMap<>();
        if (answers == null || answers.isEmpty()) {
            resp.put("success", false);
            resp.put("message", "No answers provided.");
            return resp;
        }

        int total = answers.size();
        int correct = 0;
        List<Map<String, Object>> results = new ArrayList<>();

        try (Connection conn = DatabaseConfig.getConnection()) {
            for (Map<String, Object> ans : answers) {
                int questionId = ((Number) ans.get("questionId")).intValue();
                String selectedOption = (String) ans.get("selectedOption");

                List<QuestionOption> options = practiceDAO.getOptionsForQuestion(conn, questionId);
                String correctOption = null;
                for (QuestionOption opt : options) {
                    if (opt.isCorrect()) {
                        correctOption = opt.getOptionLetter();
                        break;
                    }
                }

                boolean isRight = selectedOption != null && selectedOption.equalsIgnoreCase(correctOption);
                if (isRight) {
                    correct++;
                }

                Map<String, Object> item = new HashMap<>();
                item.put("questionId", questionId);
                item.put("selectedOption", selectedOption);
                item.put("correctOption", correctOption);
                item.put("isCorrect", isRight);
                results.add(item);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        double scorePercentage = total > 0 ? ((double) correct / total) * 100.0 : 0.0;
        scorePercentage = Math.round(scorePercentage * 10.0) / 10.0;

        PracticeAttempt attempt = new PracticeAttempt();
        attempt.setUserId(userId);
        attempt.setCategorySlug(categorySlug != null ? categorySlug : "general");
        attempt.setTotalQuestions(total);
        attempt.setCorrectAnswers(correct);
        attempt.setScorePercentage(scorePercentage);
        practiceDAO.recordAttempt(attempt);

        resp.put("success", true);
        resp.put("totalQuestions", total);
        resp.put("correctAnswers", correct);
        resp.put("scorePercentage", scorePercentage);
        resp.put("results", results);
        return resp;
    }

    public List<PracticeAttempt> getUserAttempts(int userId) {
        return practiceDAO.getUserAttempts(userId);
    }
}
