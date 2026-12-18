package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.DsaProblem;
import com.careerforge.model.DsaTopic;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DsaDAO {

    public List<DsaTopic> getTopicsWithStats(Integer userId) {
        List<DsaTopic> list = new ArrayList<>();
        String sql = "SELECT dt.*, " +
                     "(SELECT COUNT(*) FROM dsa_problems dp WHERE dp.topic_id = dt.id) AS total_problems, " +
                     (userId != null ?
                         "(SELECT COUNT(*) FROM user_dsa_progress udp JOIN dsa_problems dp ON udp.problem_id = dp.id WHERE dp.topic_id = dt.id AND udp.user_id = ? AND udp.status = 'SOLVED') AS solved_problems " :
                         "0 AS solved_problems ") +
                     "FROM dsa_topics dt ORDER BY dt.order_index ASC";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (userId != null) {
                ps.setInt(1, userId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DsaTopic t = new DsaTopic();
                    t.setId(rs.getInt("id"));
                    t.setName(rs.getString("name"));
                    t.setOrderIndex(rs.getInt("order_index"));
                    t.setTotalProblems(rs.getInt("total_problems"));
                    t.setSolvedCount(rs.getInt("solved_problems"));
                    list.add(t);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<DsaProblem> getProblems(Integer topicId, String difficulty, String status, String search, Integer userId) {
        List<DsaProblem> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT dp.*, dt.name AS topic_name ");
        if (userId != null) {
            sql.append(", COALESCE((SELECT udp.status FROM user_dsa_progress udp WHERE udp.user_id = ? AND udp.problem_id = dp.id), 'NOT_STARTED') AS user_status ");
        } else {
            sql.append(", 'NOT_STARTED' AS user_status ");
        }
        sql.append("FROM dsa_problems dp JOIN dsa_topics dt ON dp.topic_id = dt.id WHERE 1=1 ");

        List<Object> params = new ArrayList<>();
        if (userId != null) {
            params.add(userId);
        }

        if (topicId != null && topicId > 0) {
            sql.append("AND dp.topic_id = ? ");
            params.add(topicId);
        }
        if (difficulty != null && !difficulty.trim().isEmpty() && !"all".equalsIgnoreCase(difficulty)) {
            sql.append("AND LOWER(dp.difficulty) = ? ");
            params.add(difficulty.trim().toLowerCase());
        }
        if (search != null && !search.trim().isEmpty()) {
            sql.append("AND (LOWER(dp.title) LIKE ? OR LOWER(dp.company_tags) LIKE ?) ");
            String term = "%" + search.trim().toLowerCase() + "%";
            params.add(term);
            params.add(term);
        }

        sql.append("ORDER BY dt.order_index ASC, dp.id ASC");

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    DsaProblem p = mapProblem(rs);
                    p.setStatus(rs.getString("user_status"));
                    if (status != null && !status.trim().isEmpty() && !"all".equalsIgnoreCase(status)) {
                        if (!status.equalsIgnoreCase(p.getStatus())) {
                            continue;
                        }
                    }
                    list.add(p);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean updateStatus(int userId, int problemId, String status) {
        String checkSql = "SELECT id FROM user_dsa_progress WHERE user_id = ? AND problem_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setInt(1, userId);
            ps.setInt(2, problemId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String updateSql = "UPDATE user_dsa_progress SET status = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ? AND problem_id = ?";
                    try (PreparedStatement ups = conn.prepareStatement(updateSql)) {
                        ups.setString(1, status);
                        ups.setInt(2, userId);
                        ups.setInt(3, problemId);
                        return ups.executeUpdate() > 0;
                    }
                } else {
                    String insertSql = "INSERT INTO user_dsa_progress (user_id, problem_id, status) VALUES (?, ?, ?)";
                    try (PreparedStatement ips = conn.prepareStatement(insertSql)) {
                        ips.setInt(1, userId);
                        ips.setInt(2, problemId);
                        ips.setString(3, status);
                        return ips.executeUpdate() > 0;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public Map<String, Object> getUserProgressSummary(int userId) {
        Map<String, Object> summary = new HashMap<>();
        String totalSql = "SELECT COUNT(*) FROM dsa_problems";
        String solvedSql = "SELECT dp.difficulty, COUNT(*) as cnt FROM user_dsa_progress udp " +
                           "JOIN dsa_problems dp ON udp.problem_id = dp.id " +
                           "WHERE udp.user_id = ? AND udp.status = 'SOLVED' GROUP BY dp.difficulty";
        String inProgSql = "SELECT COUNT(*) FROM user_dsa_progress WHERE user_id = ? AND status = 'IN_PROGRESS'";

        int total = 0;
        int solved = 0;
        int easySolved = 0;
        int medSolved = 0;
        int hardSolved = 0;
        int inProgress = 0;

        try (Connection conn = DatabaseConfig.getConnection()) {
            try (Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(totalSql)) {
                if (rs.next()) total = rs.getInt(1);
            }
            try (PreparedStatement ps = conn.prepareStatement(solvedSql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    while (rs.next()) {
                        String diff = rs.getString("difficulty");
                        int count = rs.getInt("cnt");
                        solved += count;
                        if ("Easy".equalsIgnoreCase(diff)) easySolved = count;
                        else if ("Medium".equalsIgnoreCase(diff)) medSolved = count;
                        else if ("Hard".equalsIgnoreCase(diff)) hardSolved = count;
                    }
                }
            }
            try (PreparedStatement ps = conn.prepareStatement(inProgSql)) {
                ps.setInt(1, userId);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next()) inProgress = rs.getInt(1);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        double percent = total > 0 ? ((double) solved / total) * 100.0 : 0.0;
        summary.put("totalProblems", total);
        summary.put("solvedProblems", solved);
        summary.put("inProgressProblems", inProgress);
        summary.put("easySolved", easySolved);
        summary.put("mediumSolved", medSolved);
        summary.put("hardSolved", hardSolved);
        summary.put("completionPercentage", Math.round(percent * 10.0) / 10.0);
        return summary;
    }

    public int createProblem(DsaProblem p) {
        String sql = "INSERT INTO dsa_problems (topic_id, title, difficulty, company_tags, problem_url, description, solution_approach) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getTopicId());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getDifficulty());
            ps.setString(4, p.getCompanyTags());
            ps.setString(5, p.getProblemUrl());
            ps.setString(6, p.getDescription());
            ps.setString(7, p.getSolutionApproach());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    p.setId(id);
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean updateProblem(DsaProblem p) {
        String sql = "UPDATE dsa_problems SET topic_id = ?, title = ?, difficulty = ?, company_tags = ?, problem_url = ?, description = ?, solution_approach = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, p.getTopicId());
            ps.setString(2, p.getTitle());
            ps.setString(3, p.getDifficulty());
            ps.setString(4, p.getCompanyTags());
            ps.setString(5, p.getProblemUrl());
            ps.setString(6, p.getDescription());
            ps.setString(7, p.getSolutionApproach());
            ps.setInt(8, p.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean deleteProblem(int id) {
        String sql = "DELETE FROM dsa_problems WHERE id = ?";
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
        String sql = "SELECT COUNT(*) FROM dsa_problems";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private DsaProblem mapProblem(ResultSet rs) throws Exception {
        DsaProblem p = new DsaProblem();
        p.setId(rs.getInt("id"));
        p.setTopicId(rs.getInt("topic_id"));
        p.setTopicName(rs.getString("topic_name"));
        p.setTitle(rs.getString("title"));
        p.setDifficulty(rs.getString("difficulty"));
        p.setCompanyTags(rs.getString("company_tags"));
        p.setProblemUrl(rs.getString("problem_url"));
        p.setDescription(rs.getString("description"));
        p.setSolutionApproach(rs.getString("solution_approach"));
        return p;
    }
}
