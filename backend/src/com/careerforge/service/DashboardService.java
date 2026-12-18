package com.careerforge.service;

import com.careerforge.model.Application;
import com.careerforge.model.Job;
import com.careerforge.model.PracticeAttempt;
import com.careerforge.model.PreparationCategory;
import com.careerforge.model.User;
import com.careerforge.repository.ApplicationDAO;
import com.careerforge.repository.DsaDAO;
import com.careerforge.repository.JobDAO;
import com.careerforge.repository.NoteDAO;
import com.careerforge.repository.PracticeDAO;
import com.careerforge.repository.SavedJobDAO;
import com.careerforge.repository.UserDAO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DashboardService {
    private final UserDAO userDAO = new UserDAO();
    private final ApplicationDAO applicationDAO = new ApplicationDAO();
    private final SavedJobDAO savedJobDAO = new SavedJobDAO();
    private final JobDAO jobDAO = new JobDAO();
    private final DsaDAO dsaDAO = new DsaDAO();
    private final NoteDAO noteDAO = new NoteDAO();
    private final PracticeDAO practiceDAO = new PracticeDAO();

    public Map<String, Object> getDashboardData(int userId) {
        Map<String, Object> data = new HashMap<>();

        User user = userDAO.findById(userId);
        data.put("user", user);

        List<Application> applications = applicationDAO.findByUser(userId);
        data.put("appliedJobs", applications);
        data.put("appliedCount", applications.size());

        List<Job> savedJobs = savedJobDAO.getSavedJobsByUser(userId);
        data.put("savedJobs", savedJobs);
        data.put("savedCount", savedJobs.size());

        // Recommended jobs (first 4 active jobs matching or general)
        List<Job> recommended = jobDAO.searchAndFilter(null, null, null, null, null, null, userId);
        if (recommended.size() > 4) {
            recommended = recommended.subList(0, 4);
        }
        data.put("recommendedJobs", recommended);

        // DSA progress summary
        Map<String, Object> dsaProgress = dsaDAO.getUserProgressSummary(userId);
        data.put("dsaProgress", dsaProgress);

        // Preparation category progress
        List<PreparationCategory> categories = noteDAO.getCategories(userId);
        data.put("prepCategories", categories);

        // Recent practice attempts
        List<PracticeAttempt> attempts = practiceDAO.getUserAttempts(userId);
        data.put("recentAttempts", attempts);

        return data;
    }
}
