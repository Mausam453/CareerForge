package com.careerforge.service;

import com.careerforge.model.User;
import com.careerforge.repository.UserDAO;
import com.careerforge.util.SecurityUtil;

import java.util.HashMap;
import java.util.Map;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();

    public Map<String, Object> register(Map<String, Object> req) {
        Map<String, Object> resp = new HashMap<>();
        String email = (String) req.get("email");
        String password = (String) req.get("password");
        String name = (String) req.get("name");

        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty() || name == null || name.trim().isEmpty()) {
            resp.put("success", false);
            resp.put("message", "Name, email, and password are required.");
            return resp;
        }

        if (userDAO.findByEmail(email) != null) {
            resp.put("success", false);
            resp.put("message", "An account with this email already exists.");
            return resp;
        }

        String salt = SecurityUtil.generateSalt();
        String hash = SecurityUtil.hashPassword(password, salt);

        User user = new User();
        user.setName(name.trim());
        user.setEmail(email.trim().toLowerCase());
        user.setPasswordHash(hash);
        user.setSalt(salt);
        user.setPhone((String) req.get("phone"));
        user.setCollege((String) req.get("college"));
        user.setDegree((String) req.get("degree"));
        user.setBranch((String) req.get("branch"));

        Object gradYearObj = req.get("gradYear");
        if (gradYearObj instanceof Number) {
            user.setGradYear(((Number) gradYearObj).intValue());
        } else if (gradYearObj instanceof String) {
            try {
                user.setGradYear(Integer.parseInt((String) gradYearObj));
            } catch (Exception ignored) {}
        }
        user.setSkills((String) req.get("skills"));
        user.setRole("STUDENT");

        int id = userDAO.create(user);
        if (id > 0) {
            String token = SecurityUtil.generateToken(id, user.getEmail(), user.getRole());
            resp.put("success", true);
            resp.put("message", "Registration successful!");
            resp.put("token", token);
            resp.put("user", user);
        } else {
            resp.put("success", false);
            resp.put("message", "Failed to register user. Please try again.");
        }
        return resp;
    }

    public Map<String, Object> login(String email, String password) {
        Map<String, Object> resp = new HashMap<>();
        if (email == null || email.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            resp.put("success", false);
            resp.put("message", "Email and password are required.");
            return resp;
        }

        User user = userDAO.findByEmail(email);
        if (user == null) {
            resp.put("success", false);
            resp.put("message", "Invalid email or password.");
            return resp;
        }

        if (!SecurityUtil.verifyPassword(password, user.getSalt(), user.getPasswordHash())) {
            resp.put("success", false);
            resp.put("message", "Invalid email or password.");
            return resp;
        }

        String token = SecurityUtil.generateToken(user.getId(), user.getEmail(), user.getRole());
        resp.put("success", true);
        resp.put("message", "Login successful!");
        resp.put("token", token);
        resp.put("user", user);
        return resp;
    }

    public User getProfile(int userId) {
        return userDAO.findById(userId);
    }

    public boolean updateProfile(User user) {
        return userDAO.updateProfile(user);
    }
}
