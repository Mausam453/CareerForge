package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.Job;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JobDAO {

    public List<Job> searchAndFilter(String search, String location, String workMode, String jobType, String skills, String batch, Integer currentUserId) {
        List<Job> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT j.*, c.logo_url FROM jobs j LEFT JOIN companies c ON j.company_id = c.id WHERE j.status = 'ACTIVE' ");
        List<Object> params = new ArrayList<>();

        if (search != null && !search.trim().isEmpty()) {
            sql.append("AND (LOWER(j.title) LIKE ? OR LOWER(j.company_name) LIKE ? OR LOWER(j.required_skills) LIKE ?) ");
            String term = "%" + search.trim().toLowerCase() + "%";
            params.add(term);
            params.add(term);
            params.add(term);
        }
        if (location != null && !location.trim().isEmpty()) {
            sql.append("AND LOWER(j.location) LIKE ? ");
            params.add("%" + location.trim().toLowerCase() + "%");
        }
        if (workMode != null && !workMode.trim().isEmpty() && !"all".equalsIgnoreCase(workMode)) {
            sql.append("AND LOWER(j.work_mode) = ? ");
            params.add(workMode.trim().toLowerCase());
        }
        if (jobType != null && !jobType.trim().isEmpty() && !"all".equalsIgnoreCase(jobType)) {
            sql.append("AND LOWER(j.job_type) = ? ");
            params.add(jobType.trim().toLowerCase());
        }
        if (skills != null && !skills.trim().isEmpty()) {
            sql.append("AND LOWER(j.required_skills) LIKE ? ");
            params.add("%" + skills.trim().toLowerCase() + "%");
        }
        if (batch != null && !batch.trim().isEmpty()) {
            sql.append("AND LOWER(j.eligible_batch) LIKE ? ");
            params.add("%" + batch.trim().toLowerCase() + "%");
        }

        sql.append("ORDER BY j.id DESC");

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Job job = mapJob(rs);
                    if (currentUserId != null) {
                        job.setSaved(checkIfSaved(conn, currentUserId, job.getId()));
                        job.setHasApplied(checkIfApplied(conn, currentUserId, job.getId()));
                    }
                    list.add(job);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Job findById(int id, Integer currentUserId) {
        String sql = "SELECT j.*, c.logo_url FROM jobs j LEFT JOIN companies c ON j.company_id = c.id WHERE j.id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Job job = mapJob(rs);
                    if (currentUserId != null) {
                        job.setSaved(checkIfSaved(conn, currentUserId, job.getId()));
                        job.setHasApplied(checkIfApplied(conn, currentUserId, job.getId()));
                        job.setApplicationStatus(getApplicationStatus(conn, currentUserId, job.getId()));
                    }
                    return job;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public int create(Job job) {
        String sql = "INSERT INTO jobs (company_id, company_name, title, description, responsibilities, required_skills, location, work_mode, job_type, experience, salary, eligible_batch, deadline, status) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            if (job.getCompanyId() != null && job.getCompanyId() > 0) {
                ps.setInt(1, job.getCompanyId());
            } else {
                ps.setNull(1, java.sql.Types.INTEGER);
            }
            ps.setString(2, job.getCompanyName());
            ps.setString(3, job.getTitle());
            ps.setString(4, job.getDescription());
            ps.setString(5, job.getResponsibilities());
            ps.setString(6, job.getRequiredSkills());
            ps.setString(7, job.getLocation());
            ps.setString(8, job.getWorkMode());
            ps.setString(9, job.getJobType());
            ps.setString(10, job.getExperience());
            ps.setString(11, job.getSalary());
            ps.setString(12, job.getEligibleBatch());
            ps.setDate(13, job.getDeadline());
            ps.setString(14, job.getStatus() != null ? job.getStatus() : "ACTIVE");

            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    job.setId(id);
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Job job) {
        String sql = "UPDATE jobs SET company_id = ?, company_name = ?, title = ?, description = ?, responsibilities = ?, required_skills = ?, location = ?, work_mode = ?, job_type = ?, experience = ?, salary = ?, eligible_batch = ?, deadline = ?, status = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (job.getCompanyId() != null && job.getCompanyId() > 0) {
                ps.setInt(1, job.getCompanyId());
            } else {
                ps.setNull(1, java.sql.Types.INTEGER);
            }
            ps.setString(2, job.getCompanyName());
            ps.setString(3, job.getTitle());
            ps.setString(4, job.getDescription());
            ps.setString(5, job.getResponsibilities());
            ps.setString(6, job.getRequiredSkills());
            ps.setString(7, job.getLocation());
            ps.setString(8, job.getWorkMode());
            ps.setString(9, job.getJobType());
            ps.setString(10, job.getExperience());
            ps.setString(11, job.getSalary());
            ps.setString(12, job.getEligibleBatch());
            ps.setDate(13, job.getDeadline());
            ps.setString(14, job.getStatus());
            ps.setInt(15, job.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM jobs WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public int count() {
        String sql = "SELECT COUNT(*) FROM jobs WHERE status = 'ACTIVE'";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private boolean checkIfSaved(Connection conn, int userId, int jobId) {
        String sql = "SELECT 1 FROM saved_jobs WHERE user_id = ? AND job_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            return false;
        }
    }

    private boolean checkIfApplied(Connection conn, int userId, int jobId) {
        String sql = "SELECT 1 FROM applications WHERE user_id = ? AND job_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (Exception e) {
            return false;
        }
    }

    private String getApplicationStatus(Connection conn, int userId, int jobId) {
        String sql = "SELECT status FROM applications WHERE user_id = ? AND job_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("status");
                }
            }
        } catch (Exception e) {
            return null;
        }
        return null;
    }

    private Job mapJob(ResultSet rs) throws Exception {
        Job j = new Job();
        j.setId(rs.getInt("id"));
        int compId = rs.getInt("company_id");
        if (!rs.wasNull()) {
            j.setCompanyId(compId);
        }
        j.setCompanyName(rs.getString("company_name"));
        try {
            j.setCompanyLogo(rs.getString("logo_url"));
        } catch (Exception ignored) {}
        j.setTitle(rs.getString("title"));
        j.setDescription(rs.getString("description"));
        j.setResponsibilities(rs.getString("responsibilities"));
        j.setRequiredSkills(rs.getString("required_skills"));
        j.setLocation(rs.getString("location"));
        j.setWorkMode(rs.getString("work_mode"));
        j.setJobType(rs.getString("job_type"));
        j.setExperience(rs.getString("experience"));
        j.setSalary(rs.getString("salary"));
        j.setEligibleBatch(rs.getString("eligible_batch"));
        j.setDeadline(rs.getDate("deadline"));
        j.setStatus(rs.getString("status"));
        j.setCreatedAt(rs.getTimestamp("created_at"));
        return j;
    }
}
