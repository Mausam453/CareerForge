package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.PracticeAttempt;
import com.careerforge.model.PracticeQuestion;
import com.careerforge.model.QuestionOption;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class PracticeDAO {

    public List<PracticeQuestion> getQuestions(String categorySlug, String topic, Integer companyId, String difficulty, int limit) {
        List<PracticeQuestion> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT pq.*, c.name AS company_name FROM practice_questions pq LEFT JOIN companies c ON pq.company_id = c.id WHERE 1=1 ");
        List<Object> params = new ArrayList<>();

        if (categorySlug != null && !categorySlug.trim().isEmpty() && !"all".equalsIgnoreCase(categorySlug)) {
            sql.append("AND LOWER(pq.category_slug) = ? ");
            params.add(categorySlug.trim().toLowerCase());
        }
        if (topic != null && !topic.trim().isEmpty() && !"all".equalsIgnoreCase(topic)) {
            sql.append("AND LOWER(pq.topic) LIKE ? ");
            params.add("%" + topic.trim().toLowerCase() + "%");
        }
        if (companyId != null && companyId > 0) {
            sql.append("AND pq.company_id = ? ");
            params.add(companyId);
        }
        if (difficulty != null && !difficulty.trim().isEmpty() && !"all".equalsIgnoreCase(difficulty)) {
            sql.append("AND LOWER(pq.difficulty) = ? ");
            params.add(difficulty.trim().toLowerCase());
        }

        sql.append("ORDER BY pq.id ASC ");
        if (limit > 0) {
            sql.append("LIMIT ?");
            params.add(limit);
        }

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PracticeQuestion q = mapQuestion(rs);
                    q.setOptions(getOptionsForQuestion(conn, q.getId()));
                    list.add(q);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<QuestionOption> getOptionsForQuestion(Connection conn, int questionId) {
        List<QuestionOption> list = new ArrayList<>();
        String sql = "SELECT * FROM question_options WHERE question_id = ? ORDER BY option_letter ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, questionId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    QuestionOption opt = new QuestionOption();
                    opt.setId(rs.getInt("id"));
                    opt.setQuestionId(rs.getInt("question_id"));
                    opt.setOptionLetter(rs.getString("option_letter"));
                    opt.setOptionText(rs.getString("option_text"));
                    opt.setCorrect(rs.getBoolean("is_correct"));
                    list.add(opt);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int recordAttempt(PracticeAttempt attempt) {
        String sql = "INSERT INTO practice_attempts (user_id, category_slug, total_questions, correct_answers, score_percentage) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, attempt.getUserId());
            ps.setString(2, attempt.getCategorySlug());
            ps.setInt(3, attempt.getTotalQuestions());
            ps.setInt(4, attempt.getCorrectAnswers());
            ps.setDouble(5, attempt.getScorePercentage());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    attempt.setId(id);
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public List<PracticeAttempt> getUserAttempts(int userId) {
        List<PracticeAttempt> list = new ArrayList<>();
        String sql = "SELECT * FROM practice_attempts WHERE user_id = ? ORDER BY attempted_at DESC LIMIT 10";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PracticeAttempt a = new PracticeAttempt();
                    a.setId(rs.getInt("id"));
                    a.setUserId(rs.getInt("user_id"));
                    a.setCategorySlug(rs.getString("category_slug"));
                    a.setTotalQuestions(rs.getInt("total_questions"));
                    a.setCorrectAnswers(rs.getInt("correct_answers"));
                    a.setScorePercentage(rs.getDouble("score_percentage"));
                    a.setAttemptedAt(rs.getTimestamp("attempted_at"));
                    list.add(a);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public int createQuestion(PracticeQuestion q) {
        String sql = "INSERT INTO practice_questions (category_slug, topic, company_id, difficulty, question_text, explanation) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, q.getCategorySlug());
            ps.setString(2, q.getTopic());
            if (q.getCompanyId() != null && q.getCompanyId() > 0) {
                ps.setInt(3, q.getCompanyId());
            } else {
                ps.setNull(3, java.sql.Types.INTEGER);
            }
            ps.setString(4, q.getDifficulty());
            ps.setString(5, q.getQuestionText());
            ps.setString(6, q.getExplanation());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    q.setId(id);

                    // Insert options
                    if (q.getOptions() != null && !q.getOptions().isEmpty()) {
                        String optSql = "INSERT INTO question_options (question_id, option_letter, option_text, is_correct) VALUES (?, ?, ?, ?)";
                        try (PreparedStatement optPs = conn.prepareStatement(optSql)) {
                            for (QuestionOption opt : q.getOptions()) {
                                optPs.setInt(1, id);
                                optPs.setString(2, opt.getOptionLetter());
                                optPs.setString(3, opt.getOptionText());
                                optPs.setBoolean(4, opt.isCorrect());
                                optPs.addBatch();
                            }
                            optPs.executeBatch();
                        }
                    }
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean deleteQuestion(int id) {
        String sql = "DELETE FROM practice_questions WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public int count() {
        String sql = "SELECT COUNT(*) FROM practice_questions";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private PracticeQuestion mapQuestion(ResultSet rs) throws Exception {
        PracticeQuestion q = new PracticeQuestion();
        q.setId(rs.getInt("id"));
        q.setCategorySlug(rs.getString("category_slug"));
        q.setTopic(rs.getString("topic"));
        int compId = rs.getInt("company_id");
        if (!rs.wasNull()) q.setCompanyId(compId);
        q.setCompanyName(rs.getString("company_name"));
        q.setDifficulty(rs.getString("difficulty"));
        q.setQuestionText(rs.getString("question_text"));
        q.setExplanation(rs.getString("explanation"));
        return q;
    }
}
