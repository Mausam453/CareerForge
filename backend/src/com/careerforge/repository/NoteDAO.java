package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.Note;
import com.careerforge.model.PreparationCategory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class NoteDAO {

    public List<PreparationCategory> getCategories(Integer userId) {
        List<PreparationCategory> list = new ArrayList<>();
        String sql = "SELECT pc.*, " +
                     "(SELECT COUNT(*) FROM notes n WHERE n.category_id = pc.id) AS total_notes, " +
                     (userId != null ?
                         "(SELECT COUNT(*) FROM user_prep_progress upp JOIN notes n ON upp.note_id = n.id WHERE n.category_id = pc.id AND upp.user_id = ? AND upp.is_completed = true) AS completed_notes " :
                         "0 AS completed_notes ") +
                     "FROM preparation_categories pc ORDER BY pc.id ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (userId != null) {
                ps.setInt(1, userId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    PreparationCategory cat = new PreparationCategory();
                    cat.setId(rs.getInt("id"));
                    cat.setName(rs.getString("name"));
                    cat.setSlug(rs.getString("slug"));
                    cat.setIcon(rs.getString("icon"));
                    cat.setDescription(rs.getString("description"));
                    cat.setTotalNotes(rs.getInt("total_notes"));
                    cat.setCompletedNotes(rs.getInt("completed_notes"));
                    list.add(cat);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Note> findByCategorySlug(String slug, Integer userId) {
        List<Note> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT n.*, pc.name AS cat_name, pc.slug AS cat_slug ");
        if (userId != null) {
            sql.append(", (SELECT upp.is_completed FROM user_prep_progress upp WHERE upp.user_id = ? AND upp.note_id = n.id) AS user_completed, ");
            sql.append("(SELECT 1 FROM bookmarks bm WHERE bm.user_id = ? AND bm.note_id = n.id) AS user_bookmarked ");
        }
        sql.append("FROM notes n JOIN preparation_categories pc ON n.category_id = pc.id ");
        if (slug != null && !slug.trim().isEmpty() && !"all".equalsIgnoreCase(slug)) {
            sql.append("WHERE pc.slug = ? ");
        }
        sql.append("ORDER BY n.id ASC");

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int pIdx = 1;
            if (userId != null) {
                ps.setInt(pIdx++, userId);
                ps.setInt(pIdx++, userId);
            }
            if (slug != null && !slug.trim().isEmpty() && !"all".equalsIgnoreCase(slug)) {
                ps.setString(pIdx++, slug.trim().toLowerCase());
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Note n = mapNote(rs);
                    if (userId != null) {
                        n.setCompleted(rs.getBoolean("user_completed"));
                        n.setBookmarked(rs.getInt("user_bookmarked") == 1);
                    }
                    list.add(n);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Note findById(int id, Integer userId) {
        StringBuilder sql = new StringBuilder("SELECT n.*, pc.name AS cat_name, pc.slug AS cat_slug ");
        if (userId != null) {
            sql.append(", (SELECT upp.is_completed FROM user_prep_progress upp WHERE upp.user_id = ? AND upp.note_id = n.id) AS user_completed, ");
            sql.append("(SELECT 1 FROM bookmarks bm WHERE bm.user_id = ? AND bm.note_id = n.id) AS user_bookmarked ");
        }
        sql.append("FROM notes n JOIN preparation_categories pc ON n.category_id = pc.id WHERE n.id = ?");

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            int pIdx = 1;
            if (userId != null) {
                ps.setInt(pIdx++, userId);
                ps.setInt(pIdx++, userId);
            }
            ps.setInt(pIdx++, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Note n = mapNote(rs);
                    if (userId != null) {
                        n.setCompleted(rs.getBoolean("user_completed"));
                        n.setBookmarked(rs.getInt("user_bookmarked") == 1);
                    }
                    return n;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean toggleCompletion(int userId, int noteId) {
        String checkSql = "SELECT is_completed FROM user_prep_progress WHERE user_id = ? AND note_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setInt(1, userId);
            ps.setInt(2, noteId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    boolean current = rs.getBoolean("is_completed");
                    String updateSql = "UPDATE user_prep_progress SET is_completed = ?, updated_at = CURRENT_TIMESTAMP WHERE user_id = ? AND note_id = ?";
                    try (PreparedStatement ups = conn.prepareStatement(updateSql)) {
                        ups.setBoolean(1, !current);
                        ups.setInt(2, userId);
                        ups.setInt(3, noteId);
                        ups.executeUpdate();
                        return !current;
                    }
                } else {
                    String insertSql = "INSERT INTO user_prep_progress (user_id, note_id, is_completed) VALUES (?, ?, true)";
                    try (PreparedStatement ips = conn.prepareStatement(insertSql)) {
                        ips.setInt(1, userId);
                        ips.setInt(2, noteId);
                        ips.executeUpdate();
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean toggleBookmark(int userId, int noteId) {
        String checkSql = "SELECT 1 FROM bookmarks WHERE user_id = ? AND note_id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(checkSql)) {
            ps.setInt(1, userId);
            ps.setInt(2, noteId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    String delSql = "DELETE FROM bookmarks WHERE user_id = ? AND note_id = ?";
                    try (PreparedStatement dps = conn.prepareStatement(delSql)) {
                        dps.setInt(1, userId);
                        dps.setInt(2, noteId);
                        dps.executeUpdate();
                        return false;
                    }
                } else {
                    String insSql = "INSERT INTO bookmarks (user_id, note_id) VALUES (?, ?)";
                    try (PreparedStatement ips = conn.prepareStatement(insSql)) {
                        ips.setInt(1, userId);
                        ips.setInt(2, noteId);
                        ips.executeUpdate();
                        return true;
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public int create(Note note) {
        String sql = "INSERT INTO notes (category_id, topic_name, easy_explanation, important_concepts, examples, interview_tips, faqs) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, note.getCategoryId());
            ps.setString(2, note.getTopicName());
            ps.setString(3, note.getEasyExplanation());
            ps.setString(4, note.getImportantConcepts());
            ps.setString(5, note.getExamples());
            ps.setString(6, note.getInterviewTips());
            ps.setString(7, note.getFaqs());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    note.setId(id);
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Note note) {
        String sql = "UPDATE notes SET category_id = ?, topic_name = ?, easy_explanation = ?, important_concepts = ?, examples = ?, interview_tips = ?, faqs = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, note.getCategoryId());
            ps.setString(2, note.getTopicName());
            ps.setString(3, note.getEasyExplanation());
            ps.setString(4, note.getImportantConcepts());
            ps.setString(5, note.getExamples());
            ps.setString(6, note.getInterviewTips());
            ps.setString(7, note.getFaqs());
            ps.setInt(8, note.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM notes WHERE id = ?";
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
        String sql = "SELECT COUNT(*) FROM notes";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Note mapNote(ResultSet rs) throws Exception {
        Note n = new Note();
        n.setId(rs.getInt("id"));
        n.setCategoryId(rs.getInt("category_id"));
        n.setCategoryName(rs.getString("cat_name"));
        n.setCategorySlug(rs.getString("cat_slug"));
        n.setTopicName(rs.getString("topic_name"));
        n.setEasyExplanation(rs.getString("easy_explanation"));
        n.setImportantConcepts(rs.getString("important_concepts"));
        n.setExamples(rs.getString("examples"));
        n.setInterviewTips(rs.getString("interview_tips"));
        n.setFaqs(rs.getString("faqs"));
        n.setCreatedAt(rs.getTimestamp("created_at"));
        return n;
    }
}
