package com.careerforge.controller;

import com.careerforge.service.DashboardService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.SecurityUtil;
import com.sun.net.httpserver.HttpExchange;

import java.util.Map;

public class DashboardController extends BaseController {
    private final DashboardService dashboardService = new DashboardService();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        if ("/api/dashboard/stats".equals(path) && "GET".equalsIgnoreCase(method)) {
            SecurityUtil.TokenData auth = requireAuth(exchange);
            if (auth == null) return;

            Map<String, Object> data = dashboardService.getDashboardData(auth.userId);
            HttpUtil.sendJson(exchange, 200, data);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Endpoint not found");
    }
}
