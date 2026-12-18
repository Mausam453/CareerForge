package com.careerforge.service;

import com.careerforge.model.Application;
import com.careerforge.model.Job;
import com.careerforge.repository.ApplicationDAO;
import com.careerforge.repository.JobDAO;
import com.careerforge.repository.SavedJobDAO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class JobService {
    private final JobDAO jobDAO = new JobDAO();
    private final ApplicationDAO applicationDAO = new ApplicationDAO();
    private final SavedJobDAO savedJobDAO = new SavedJobDAO();

    public List<Job> searchJobs(String search, String location, String workMode, String jobType, String skills, String batch, Integer currentUserId) {
        return jobDAO.searchAndFilter(search, location, workMode, jobType, skills, batch, currentUserId);
    }

    public Job getJobDetails(int jobId, Integer currentUserId) {
        return jobDAO.findById(jobId, currentUserId);
    }

    public Map<String, Object> applyJob(int userId, int jobId, String resumeLink, String coverNote) {
        Map<String, Object> resp = new HashMap<>();
        if (applicationDAO.hasUserApplied(userId, jobId)) {
            resp.put("success", false);
            resp.put("message", "You have already submitted an application for this position.");
            return resp;
        }

        Application app = new Application();
        app.setUserId(userId);
        app.setJobId(jobId);
        app.setStatus("APPLIED");
        app.setResumeLink(resumeLink);
        app.setCoverNote(coverNote);

        int id = applicationDAO.create(app);
        if (id > 0) {
            resp.put("success", true);
            resp.put("message", "Application submitted successfully!");
            resp.put("applicationId", id);
        } else {
            resp.put("success", false);
            resp.put("message", "Failed to submit application. Please try again.");
        }
        return resp;
    }

    public Map<String, Object> toggleSaveJob(int userId, int jobId) {
        Map<String, Object> resp = new HashMap<>();
        boolean isSaved = savedJobDAO.isSaved(userId, jobId);
        if (isSaved) {
            savedJobDAO.unsaveJob(userId, jobId);
            resp.put("saved", false);
            resp.put("message", "Job removed from saved list.");
        } else {
            savedJobDAO.saveJob(userId, jobId);
            resp.put("saved", true);
            resp.put("message", "Job bookmarked successfully!");
        }
        resp.put("success", true);
        return resp;
    }

    public List<Job> getSavedJobs(int userId) {
        return savedJobDAO.getSavedJobsByUser(userId);
    }
}
