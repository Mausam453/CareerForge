package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.Job;
import com.careerforge.model.SavedJob;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class SavedJobDAO {

    public boolean toggleSave(int userId, int jobId) {
        if (isSaved(userId, jobId)) {
            return unsaveJob(userId, jobId);
        } else {
            return saveJob(userId, jobId);
        }
    }

    public boolean saveJob(int userId, int jobId) {
        String sql = "INSERT INTO saved_jobs (user_id, job_id) VALUES (?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            // Already saved or foreign key violation
            return false;
        }
    }

    public boolean unsaveJob(int userId, int jobId) {
        String sql = "DELETE FROM saved_jobs WHERE user_id = ? AND job_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean isSaved(int userId, int jobId) {
        String sql = "SELECT 1 FROM saved_jobs WHERE user_id = ? AND job_id = ?";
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

    public List<Job> getSavedJobsByUser(int userId) {
        List<Job> list = new ArrayList<>();
        String sql = "SELECT j.*, c.logo_url FROM saved_jobs sj " +
                     "JOIN jobs j ON sj.job_id = j.id " +
                     "LEFT JOIN companies c ON j.company_id = c.id " +
                     "WHERE sj.user_id = ? ORDER BY sj.saved_at DESC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Job j = new Job();
                    j.setId(rs.getInt("id"));
                    int compId = rs.getInt("company_id");
                    if (!rs.wasNull()) j.setCompanyId(compId);
                    j.setCompanyName(rs.getString("company_name"));
                    j.setCompanyLogo(rs.getString("logo_url"));
                    j.setTitle(rs.getString("title"));
                    j.setDescription(rs.getString("description"));
                    j.setLocation(rs.getString("location"));
                    j.setWorkMode(rs.getString("work_mode"));
                    j.setJobType(rs.getString("job_type"));
                    j.setSalary(rs.getString("salary"));
                    j.setExperience(rs.getString("experience"));
                    j.setEligibleBatch(rs.getString("eligible_batch"));
                    j.setSaved(true);
                    list.add(j);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
