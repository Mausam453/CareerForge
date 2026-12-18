package com.careerforge.controller;

import com.careerforge.util.HttpUtil;
import com.careerforge.util.JsonUtil;
import com.careerforge.util.SecurityUtil;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;

public abstract class BaseController implements HttpHandler {

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        HttpUtil.setCorsHeaders(exchange);
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return;
        }

        try {
            process(exchange);
        } catch (Exception e) {
            e.printStackTrace();
            HttpUtil.sendError(exchange, 500, "Internal server error: " + e.getMessage());
        }
    }

    protected abstract void process(HttpExchange exchange) throws Exception;

    protected SecurityUtil.TokenData requireAuth(HttpExchange exchange) throws IOException {
        SecurityUtil.TokenData user = HttpUtil.getAuthUser(exchange);
        if (user == null) {
            HttpUtil.sendError(exchange, 401, "Unauthorized: Please log in to continue.");
            return null;
        }
        return user;
    }

    protected SecurityUtil.TokenData requireAdmin(HttpExchange exchange) throws IOException {
        SecurityUtil.TokenData user = requireAuth(exchange);
        if (user == null) return null;
        if (!"ADMIN".equalsIgnoreCase(user.role)) {
            HttpUtil.sendError(exchange, 403, "Forbidden: Administrator privileges required.");
            return null;
        }
        return user;
    }
}
