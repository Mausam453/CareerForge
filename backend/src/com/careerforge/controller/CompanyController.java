package com.careerforge.controller;

import com.careerforge.model.Company;
import com.careerforge.service.CompanyService;
import com.careerforge.util.HttpUtil;
import com.sun.net.httpserver.HttpExchange;

import java.util.List;

public class CompanyController extends BaseController {
    private final CompanyService companyService = new CompanyService();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        if (path.matches("^/api/companies/\\d+$") && "GET".equalsIgnoreCase(method)) {
            int companyId = HttpUtil.extractPathId(exchange, "/api/companies");
            Company company = companyService.getCompanyDetails(companyId);
            if (company != null) {
                HttpUtil.sendJson(exchange, 200, company);
            } else {
                HttpUtil.sendError(exchange, 404, "Company not found.");
            }
            return;
        }

        if ("/api/companies".equals(path) && "GET".equalsIgnoreCase(method)) {
            List<Company> list = companyService.getAllCompanies();
            HttpUtil.sendJson(exchange, 200, list);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Endpoint not found");
    }
}
