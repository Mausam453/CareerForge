package com.careerforge.controller;

import com.careerforge.model.Note;
import com.careerforge.model.PreparationCategory;
import com.careerforge.service.PreparationService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.SecurityUtil;
import com.sun.net.httpserver.HttpExchange;

import java.util.List;
import java.util.Map;

public class PreparationController extends BaseController {
    private final PreparationService preparationService = new PreparationService();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();
        SecurityUtil.TokenData auth = HttpUtil.getAuthUser(exchange);
        Integer userId = auth != null ? auth.userId : null;

        if ("/api/prep/categories".equals(path) && "GET".equalsIgnoreCase(method)) {
            List<PreparationCategory> list = preparationService.getCategories(userId);
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        if (path.matches("^/api/prep/notes/\\d+/complete$") && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to track your preparation progress.");
                return;
            }
            int noteId = HttpUtil.extractPathId(exchange, "/api/prep/notes");
            Map<String, Object> result = preparationService.toggleCompletion(auth.userId, noteId);
            HttpUtil.sendJson(exchange, 200, result);
            return;
        }

        if (path.matches("^/api/prep/notes/\\d+/bookmark$") && "POST".equalsIgnoreCase(method)) {
            if (auth == null) {
                HttpUtil.sendError(exchange, 401, "Please log in to bookmark revision notes.");
                return;
            }
            int noteId = HttpUtil.extractPathId(exchange, "/api/prep/notes");
            Map<String, Object> result = preparationService.toggleBookmark(auth.userId, noteId);
            HttpUtil.sendJson(exchange, 200, result);
            return;
        }

        if (path.matches("^/api/prep/notes/\\d+$") && "GET".equalsIgnoreCase(method)) {
            int noteId = HttpUtil.extractPathId(exchange, "/api/prep/notes");
            Note note = preparationService.getNote(noteId, userId);
            if (note != null) {
                HttpUtil.sendJson(exchange, 200, note);
            } else {
                HttpUtil.sendError(exchange, 404, "Revision note not found.");
            }
            return;
        }

        if ("/api/prep/notes".equals(path) && "GET".equalsIgnoreCase(method)) {
            Map<String, String> q = HttpUtil.parseQueryParams(exchange);
            String categorySlug = q.get("category");
            List<Note> list = preparationService.getNotes(categorySlug, userId);
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Endpoint not found");
    }
}
