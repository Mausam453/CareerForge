package com.careerforge.service;

import com.careerforge.model.DsaProblem;
import com.careerforge.model.DsaTopic;
import com.careerforge.repository.DsaDAO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DsaService {
    private final DsaDAO dsaDAO = new DsaDAO();

    public List<DsaTopic> getTopics(Integer userId) {
        return dsaDAO.getTopicsWithStats(userId);
    }

    public List<DsaProblem> getProblems(Integer topicId, String difficulty, String status, String search, Integer userId) {
        return dsaDAO.getProblems(topicId, difficulty, status, search, userId);
    }

    public Map<String, Object> updateProblemStatus(int userId, int problemId, String status) {
        Map<String, Object> resp = new HashMap<>();
        if (status == null || (!status.equalsIgnoreCase("NOT_STARTED") && !status.equalsIgnoreCase("IN_PROGRESS") && !status.equalsIgnoreCase("SOLVED"))) {
            resp.put("success", false);
            resp.put("message", "Invalid status value.");
            return resp;
        }

        boolean updated = dsaDAO.updateStatus(userId, problemId, status.toUpperCase());
        resp.put("success", updated);
        resp.put("status", status.toUpperCase());
        resp.put("message", "DSA problem status updated to " + status.toUpperCase());
        resp.put("progress", dsaDAO.getUserProgressSummary(userId));
        return resp;
    }

    public Map<String, Object> getUserProgressSummary(int userId) {
        return dsaDAO.getUserProgressSummary(userId);
    }
}
