package com.careerforge.controller;

import com.careerforge.model.PracticeAttempt;
import com.careerforge.model.PracticeQuestion;
import com.careerforge.service.PracticeService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.JsonUtil;
import com.careerforge.util.SecurityUtil;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.HttpExchange;

import java.lang.reflect.Type;
import java.util.List;
import java.util.Map;

public class PracticeController extends BaseController {
    private final PracticeService practiceService = new PracticeService();
    private static final Type MAP_TYPE = new TypeToken<Map<String, Object>>() {}.getType();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();
        SecurityUtil.TokenData auth = HttpUtil.getAuthUser(exchange);

        if ("/api/practice/history".equals(path) && "GET".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to view practice attempt history.");
                return;
            }
            List<PracticeAttempt> history = practiceService.getUserAttempts(auth.userId);
            HttpUtil.sendJson(exchange, 200, history);
            return;
        }

        if ("/api/practice/submit".equals(path) && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to record test attempts.");
                return;
            }
            String body = HttpUtil.readBody(exchange);
            Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
            String categorySlug = (String) req.get("categorySlug");
            List<Map<String, Object>> answers = (List<Map<String, Object>>) req.get("answers");

            Map<String, Object> result = practiceService.submitQuiz(auth.userId, categorySlug, answers);
            HttpUtil.sendJson(exchange, 200, result);
            return;
        }

        if ("/api/practice/questions".equals(path) && "GET".equalsIgnoreCase(method)) {
            Map<String, String> q = HttpUtil.parseQueryParams(exchange);
            String categorySlug = q.get("category");
            String topic = q.get("topic");
            String difficulty = q.get("difficulty");
            Integer companyId = null;
            if (q.containsKey("companyId") && !q.get("companyId").isEmpty()) {
                try {
                    companyId = Integer.parseInt(q.get("companyId"));
                } catch (Exception ignored) {}
            }
            int limit = 20;
            if (q.containsKey("limit") && !q.get("limit").isEmpty()) {
                try {
                    limit = Integer.parseInt(q.get("limit"));
                } catch (Exception ignored) {}
            }

            List<PracticeQuestion> list = practiceService.getQuestions(categorySlug, topic, companyId, difficulty, limit);
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Endpoint not found");
    }
}
