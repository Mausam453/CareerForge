package com.careerforge.controller;

import com.careerforge.model.DsaProblem;
import com.careerforge.model.DsaTopic;
import com.careerforge.service.DsaService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.JsonUtil;
import com.careerforge.util.SecurityUtil;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.HttpExchange;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public class DsaController extends BaseController {
    private final DsaService dsaService = new DsaService();
    private static final Type MAP_TYPE = new TypeToken<Map<String, Object>>() {}.getType();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();
        SecurityUtil.TokenData auth = HttpUtil.getAuthUser(exchange);
        Integer userId = auth != null ? auth.userId : null;

        if ("/api/dsa/topics".equals(path) && "GET".equalsIgnoreCase(method)) {
            List<DsaTopic> list = dsaService.getTopics(userId);
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        if ("/api/dsa/progress".equals(path) && "GET".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to view DSA progress statistics.");
                return;
            }
            Map<String, Object> stats = dsaService.getUserProgressSummary(auth.userId);
            HttpUtil.sendJson(exchange, 200, stats);
            return;
        }

        if ("/api/dsa/status".equals(path) && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to record DSA problem progress.");
                return;
            }
            String body = HttpUtil.readBody(exchange);
            Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
            int problemId = ((Number) req.get("problemId")).intValue();
            String status = (String) req.get("status");

            Map<String, Object> result = dsaService.updateProblemStatus(auth.userId, problemId, status);
            HttpUtil.sendJson(exchange, 200, result);
            return;
        }

        if (path.matches("^/api/dsa/problems/\\d+/status$") && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to record DSA problem progress.");
                return;
            }
            int problemId = HttpUtil.extractPathId(exchange, "/api/dsa/problems");
            String body = HttpUtil.readBody(exchange);
            Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
            String status = (String) req.get("status");

            Map<String, Object> result = dsaService.updateProblemStatus(auth.userId, problemId, status);
            HttpUtil.sendJson(exchange, 200, result);
            return;
        }

        if ("/api/dsa/problems".equals(path) && "GET".equalsIgnoreCase(method)) {
            Map<String, String> q = HttpUtil.parseQueryParams(exchange);
            Integer topicId = null;
            if (q.containsKey("topicId") && !q.get("topicId").isEmpty()) {
                try {
                    topicId = Integer.parseInt(q.get("topicId"));
                } catch (Exception ignored) {}
            }
            String difficulty = q.get("difficulty");
            String status = q.get("status");
            String search = q.get("search");

            List<DsaProblem> list = dsaService.getProblems(topicId, difficulty, status, search, userId);
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Endpoint not found");
    }
}
