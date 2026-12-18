package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.Application;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class ApplicationDAO {

    public int create(Application app) {
        String sql = "INSERT INTO applications (user_id, job_id, status, resume_link, cover_note) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, app.getUserId());
            ps.setInt(2, app.getJobId());
            ps.setString(3, app.getStatus() != null ? app.getStatus() : "APPLIED");
            ps.setString(4, app.getResumeLink());
            ps.setString(5, app.getCoverNote());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    app.setId(id);
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public List<Application> findByUser(int userId) {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, j.title AS job_title, j.company_name, u.name AS user_name, u.email AS user_email, u.college AS user_college " +
                     "FROM applications a " +
                     "JOIN jobs j ON a.job_id = j.id " +
                     "JOIN users u ON a.user_id = u.id " +
                     "WHERE a.user_id = ? ORDER BY a.applied_at DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapApplication(rs));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Application> getAllApplications() {
        List<Application> list = new ArrayList<>();
        String sql = "SELECT a.*, j.title AS job_title, j.company_name, u.name AS user_name, u.email AS user_email, u.college AS user_college " +
                     "FROM applications a " +
                     "JOIN jobs j ON a.job_id = j.id " +
                     "JOIN users u ON a.user_id = u.id " +
                     "ORDER BY a.applied_at DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapApplication(rs));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int applicationId, String status) {
        String sql = "UPDATE applications SET status = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, applicationId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean hasUserApplied(int userId, int jobId) {
        String sql = "SELECT 1 FROM applications WHERE user_id = ? AND job_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            return false;
        }
    }

    public int count() {
        String sql = "SELECT COUNT(*) FROM applications";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Application mapApplication(ResultSet rs) throws Exception {
        Application a = new Application();
        a.setId(rs.getInt("id"));
        a.setUserId(rs.getInt("user_id"));
        a.setUserName(rs.getString("user_name"));
        a.setUserEmail(rs.getString("user_email"));
        a.setUserCollege(rs.getString("user_college"));
        a.setJobId(rs.getInt("job_id"));
        a.setJobTitle(rs.getString("job_title"));
        a.setCompanyName(rs.getString("company_name"));
        a.setStatus(rs.getString("status"));
        a.setResumeLink(rs.getString("resume_link"));
        a.setCoverNote(rs.getString("cover_note"));
        a.setAppliedAt(rs.getTimestamp("applied_at"));
        return a;
    }
}
