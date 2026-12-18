package com.careerforge.controller;

import com.careerforge.model.Application;
import com.careerforge.model.Company;
import com.careerforge.model.DsaProblem;
import com.careerforge.model.Job;
import com.careerforge.model.Note;
import com.careerforge.model.PracticeQuestion;
import com.careerforge.model.User;
import com.careerforge.service.AdminService;
import com.careerforge.util.HttpUtil;
import com.careerforge.util.JsonUtil;
import com.careerforge.util.SecurityUtil;
import com.google.gson.reflect.TypeToken;
import com.sun.net.httpserver.HttpExchange;

import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminController extends BaseController {
    private final AdminService adminService = new AdminService();
    private static final Type MAP_TYPE = new TypeToken<Map<String, Object>>() {}.getType();

    @Override
    protected void process(HttpExchange exchange) throws Exception {
        SecurityUtil.TokenData admin = requireAdmin(exchange);
        if (admin == null) return;

        String path = exchange.getRequestURI().getPath();
        String method = exchange.getRequestMethod();

        // 1. Overall System Stats
        if ("/api/admin/stats".equals(path) && "GET".equalsIgnoreCase(method)) {
            Map<String, Object> stats = adminService.getSystemStats();
            HttpUtil.sendJson(exchange, 200, stats);
            return;
        }

        // 2. Applications
        if ("/api/admin/applications".equals(path) && "GET".equalsIgnoreCase(method)) {
            List<Application> apps = adminService.getAllApplications();
            HttpUtil.sendJson(exchange, 200, apps);
            return;
        }
        if (path.matches("^/api/admin/applications/\\d+/status$") && ("PUT".equalsIgnoreCase(method) || "POST".equalsIgnoreCase(method))) {
            int appId = HttpUtil.extractPathId(exchange, "/api/admin/applications");
            String body = HttpUtil.readBody(exchange);
            Map<String, Object> req = JsonUtil.fromJson(body, MAP_TYPE);
            String status = (String) req.get("status");
            boolean updated = adminService.updateApplicationStatus(appId, status);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", updated);
            resp.put("message", updated ? "Status updated to " + status : "Failed to update status");
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }

        // 3. Registered Users
        if ("/api/admin/users".equals(path) && "GET".equalsIgnoreCase(method)) {
            List<User> users = adminService.getAllUsers();
            HttpUtil.sendJson(exchange, 200, users);
            return;
        }

        // 4. Jobs CRUD
        if ("/api/admin/jobs".equals(path) && "POST".equalsIgnoreCase(method)) {
            String body = HttpUtil.readBody(exchange);
            Job job = JsonUtil.fromJson(body, Job.class);
            int id = adminService.createJob(job);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", id > 0);
            resp.put("id", id);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/jobs/\\d+$") && "PUT".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/jobs");
            String body = HttpUtil.readBody(exchange);
            Job job = JsonUtil.fromJson(body, Job.class);
            job.setId(id);
            boolean updated = adminService.updateJob(job);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", updated);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/jobs/\\d+$") && "DELETE".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/jobs");
            boolean deleted = adminService.deleteJob(id);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", deleted);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }

        // 5. Companies CRUD
        if ("/api/admin/companies".equals(path) && "POST".equalsIgnoreCase(method)) {
            String body = HttpUtil.readBody(exchange);
            Company c = JsonUtil.fromJson(body, Company.class);
            int id = adminService.createCompany(c);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", id > 0);
            resp.put("id", id);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/companies/\\d+$") && "PUT".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/companies");
            String body = HttpUtil.readBody(exchange);
            Company c = JsonUtil.fromJson(body, Company.class);
            c.setId(id);
            boolean updated = adminService.updateCompany(c);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", updated);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/companies/\\d+$") && "DELETE".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/companies");
            boolean deleted = adminService.deleteCompany(id);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", deleted);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }

        // 6. DSA Problems CRUD
        if ("/api/admin/dsa".equals(path) && "POST".equalsIgnoreCase(method)) {
            String body = HttpUtil.readBody(exchange);
            DsaProblem p = JsonUtil.fromJson(body, DsaProblem.class);
            int id = adminService.createDsaProblem(p);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", id > 0);
            resp.put("id", id);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/dsa/\\d+$") && "PUT".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/dsa");
            String body = HttpUtil.readBody(exchange);
            DsaProblem p = JsonUtil.fromJson(body, DsaProblem.class);
            p.setId(id);
            boolean updated = adminService.updateDsaProblem(p);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", updated);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/dsa/\\d+$") && "DELETE".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/dsa");
            boolean deleted = adminService.deleteDsaProblem(id);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", deleted);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }

        // 7. Practice Questions CRUD
        if ("/api/admin/questions".equals(path) && "POST".equalsIgnoreCase(method)) {
            String body = HttpUtil.readBody(exchange);
            PracticeQuestion q = JsonUtil.fromJson(body, PracticeQuestion.class);
            int id = adminService.createQuestion(q);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", id > 0);
            resp.put("id", id);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/questions/\\d+$") && "DELETE".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/questions");
            boolean deleted = adminService.deleteQuestion(id);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", deleted);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }

        // 8. Notes CRUD
        if ("/api/admin/notes".equals(path) && "POST".equalsIgnoreCase(method)) {
            String body = HttpUtil.readBody(exchange);
            Note n = JsonUtil.fromJson(body, Note.class);
            int id = adminService.createNote(n);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", id > 0);
            resp.put("id", id);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/notes/\\d+$") && "PUT".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/notes");
            String body = HttpUtil.readBody(exchange);
            Note n = JsonUtil.fromJson(body, Note.class);
            n.setId(id);
            boolean updated = adminService.updateNote(n);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", updated);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }
        if (path.matches("^/api/admin/notes/\\d+$") && "DELETE".equalsIgnoreCase(method)) {
            int id = HttpUtil.extractPathId(exchange, "/api/admin/notes");
            boolean deleted = adminService.deleteNote(id);
            Map<String, Object> resp = new HashMap<>();
            resp.put("success", deleted);
            HttpUtil.sendJson(exchange, 200, resp);
            return;
        }

        HttpUtil.sendError(exchange, 404, "Admin endpoint not found");
    }
}
