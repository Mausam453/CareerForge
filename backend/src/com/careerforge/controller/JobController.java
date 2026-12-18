package com.careerforge.controller;

import com.careerforge.model.Job;
import com.careerforge.service.JobService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.JsonUtil;
import com.careerforge.util.SecurityUtil;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.HttpExchange;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public class JobController extends BaseController {
    private final JobService jobService = new JobService();
    private static final Type MAP_TYPE = new TypeToken<Map<String, Object>>() {}.getType();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();
        SecurityUtil.TokenData auth = HttpUtil.getAuthUser(exchange);
        Integer currentUserId = auth != null ? auth.userId : null;

        if ("/api/jobs/saved".equals(path) && "GET".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to view saved jobs.");
                return;
            }
            List<Job> saved = jobService.getSavedJobs(auth.userId);
            HttpUtil.sendJson(exchange, 200, saved);
            return;
        }

        // Check if applying to job: /api/jobs/{id}/apply
        if (path.matches("^/api/jobs/\\d+/apply$") && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to submit a job application.");
                return;
            }
            int jobId = HttpUtil.extractPathId(exchange, "/api/jobs");
            String body = HttpUtil.readBody(exchange);
            Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
            String resumeLink = req != null ? (String) req.get("resumeLink") : null;
            String coverNote = req != null ? (String) req.get("coverNote") : null;
            Map<String, Object> result = jobService.applyJob(auth.userId, jobId, resumeLink, coverNote);
            int status = (boolean) result.get("success") ? 200 : 400;
            HttpUtil.sendJson(exchange, status, result);
            return;
        }

        // Check if saving/bookmarking job: /api/jobs/{id}/save
        if (path.matches("^/api/jobs/\\d+/save$") && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to bookmark jobs.");
                return;
            }
            int jobId = HttpUtil.extractPathId(exchange, "/api/jobs");
            Map<String, Object> result = jobService.toggleSaveJob(auth.userId, jobId);
            HttpUtil.sendJson(exchange, 200, result);
            return;
        }

        // Check single job by ID: /api/jobs/{id}
        if (path.matches("^/api/jobs/\\d+$") && "GET".equalsIgnoreCase(method)) {
            int jobId = HttpUtil.extractPathId(exchange, "/api/jobs");
            Job job = jobService.getJobDetails(jobId, currentUserId);
            if (job != null) {
                HttpUtil.sendJson(exchange, 200, job);
            } else {
                HttpUtil.sendError(exchange, 404, "Job not found.");
            }
            return;
        }

        // Search & filter jobs: /api/jobs
        if ("/api/jobs".equals(path) && "GET".equalsIgnoreCase(method)) {
            Map<String, String> q = HttpUtil.parseQueryParams(exchange);
            String search = q.get("search");
            String location = q.get("location");
            String workMode = q.get("workMode");
            String jobType = q.get("jobType");
            String skills = q.get("skills");
            String batch = q.get("batch");

            List<Job> list = jobService.searchJobs(search, location, workMode, jobType, skills, batch, currentUserId);
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Endpoint not found");
    }
}
