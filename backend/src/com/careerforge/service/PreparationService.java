package com.careerforge.service;

import com.careerforge.model.Note;
import com.careerforge.model.PreparationCategory;
import com.careerforge.repository.NoteDAO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PreparationService {
    private final NoteDAO noteDAO = new NoteDAO();

    public List<PreparationCategory> getCategories(Integer userId) {
        return noteDAO.getCategories(userId);
    }

    public List<Note> getNotes(String categorySlug, Integer userId) {
        return noteDAO.findByCategorySlug(categorySlug, userId);
    }

    public Note getNote(int id, Integer userId) {
        return noteDAO.findById(id, userId);
    }

    public Map<String, Object> toggleCompletion(int userId, int noteId) {
        boolean completed = noteDAO.toggleCompletion(userId, noteId);
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("completed", completed);
        resp.put("message", completed ? "Marked as completed!" : "Marked as incomplete.");
        return resp;
    }

    public Map<String, Object> toggleBookmark(int userId, int noteId) {
        boolean bookmarked = noteDAO.toggleBookmark(userId, noteId);
        Map<String, Object> resp = new HashMap<>();
        resp.put("success", true);
        resp.put("bookmarked", bookmarked);
        resp.put("message", bookmarked ? "Note bookmarked!" : "Bookmark removed.");
        return resp;
    }
}
