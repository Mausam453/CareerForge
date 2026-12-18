package com.careerforge.controller;

import com.careerforge.model.User;
import com.careerforge.service.AuthService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.JsonUtil;
import com.careerforge.util.SecurityUtil;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.HttpExchange;

import java.lang.reflect.Type;
import java.util.Map;

public class AuthController extends BaseController {
    private final AuthService authService = new AuthService();
    private static final Type MAP_TYPE = new TypeToken<Map<String, Object>>() {}.getType();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        if (path.endsWith("/register") && "POST".equalsIgnoreCase(method)) {
            handleRegister(exchange);
        } else if (path.endsWith("/login") && "POST".equalsIgnoreCase(method)) {
            handleLogin(exchange);
        } else if (path.endsWith("/me") && "GET".equalsIgnoreCase(method)) {
            handleGetMe(exchange);
        } else if (path.endsWith("/update-profile") && ("PUT".equalsIgnoreCase(method) || "POST".equalsIgnoreCase(method))) {
            handleUpdateProfile(exchange);
        } else {
            HttpUtil.sendError(exchange, 404, "Endpoint not found");
        }
    }

    private void handleRegister(HttpExchange exchange) throws Exception {
        String body = HttpUtil.readBody(exchange);
        Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
        Map<String, Object> result = authService.register(req);
        int status = (boolean) result.get("success") ? 200 : 400;
        HttpUtil.sendJson(exchange, status, result);
    }

    private void handleLogin(HttpExchange exchange) throws Exception {
        String body = HttpUtil.readBody(exchange);
        Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
        String email = (String) req.get("email");
        String password = (String) req.get("password");
        Map<String, Object> result = authService.login(email, password);
        int status = (boolean) result.get("success") ? 200 : 401;
        HttpUtil.sendJson(exchange, status, result);
    }

    private void handleGetMe(HttpExchange exchange) throws Exception {
        SecurityUtil.TokenData auth = requireAuth(exchange);
        if (auth == null) return;
        User user = authService.getProfile(auth.userId);
        if (user != null) {
            HttpUtil.sendJson(exchange, 200, user);
        } else {
            HttpUtil.sendError(exchange, 404, "User profile not found");
        }
    }

    private void handleUpdateProfile(HttpExchange exchange) throws Exception {
        SecurityUtil.TokenData auth = requireAuth(exchange);
        if (auth == null) return;

        String body = HttpUtil.readBody(exchange);
        User incoming = JsonUtil.fromJson(body, User.class);
        incoming.setId(auth.userId);
        boolean success = authService.updateProfile(incoming);
        if (success) {
            User updated = authService.getProfile(auth.userId);
            HttpUtil.sendJson(exchange, 200, updated);
        } else {
            HttpUtil.sendError(exchange, 400, "Failed to update profile");
        }
    }
}
