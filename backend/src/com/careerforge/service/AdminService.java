package com.careerforge.service;

import com.careerforge.model.Application;
import com.careerforge.model.Company;
import com.careerforge.model.DsaProblem;
import com.careerforge.model.Job;
import com.careerforge.model.Note;
import com.careerforge.model.PracticeQuestion;
import com.careerforge.model.User;
import com.careerforge.repository.ApplicationDAO;
import com.careerforge.repository.CompanyDAO;
import com.careerforge.repository.DsaDAO;
import com.careerforge.repository.JobDAO;
import com.careerforge.repository.NoteDAO;
import com.careerforge.repository.PracticeDAO;
import com.careerforge.repository.UserDAO;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AdminService {
    private final JobDAO jobDAO = new JobDAO();
    private final CompanyDAO companyDAO = new CompanyDAO();
    private final ApplicationDAO applicationDAO = new ApplicationDAO();
    private final UserDAO userDAO = new UserDAO();
    private final DsaDAO dsaDAO = new DsaDAO();
    private final PracticeDAO practiceDAO = new PracticeDAO();
    private final NoteDAO noteDAO = new NoteDAO();

    public Map<String, Object> getSystemStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalJobs", jobDAO.count());
        stats.put("totalCompanies", companyDAO.count());
        stats.put("totalApplications", applicationDAO.count());
        stats.put("totalUsers", userDAO.count());
        stats.put("totalDsaProblems", dsaDAO.count());
        stats.put("totalQuestions", practiceDAO.count());
        stats.put("totalNotes", noteDAO.count());
        return stats;
    }

    // Job CRUD
    public int createJob(Job job) { return jobDAO.create(job); }
    public boolean updateJob(Job job) { return jobDAO.update(job); }
    public boolean deleteJob(int id) { return jobDAO.delete(id); }

    // Company CRUD
    public int createCompany(Company company) { return companyDAO.create(company); }
    public boolean updateCompany(Company company) { return companyDAO.update(company); }
    public boolean deleteCompany(int id) { return companyDAO.delete(id); }

    // DSA Problem CRUD
    public int createDsaProblem(DsaProblem problem) { return dsaDAO.createProblem(problem); }
    public boolean updateDsaProblem(DsaProblem problem) { return dsaDAO.updateProblem(problem); }
    public boolean deleteDsaProblem(int id) { return dsaDAO.deleteProblem(id); }

    // Practice Question CRUD
    public int createQuestion(PracticeQuestion question) { return practiceDAO.createQuestion(question); }
    public boolean deleteQuestion(int id) { return practiceDAO.deleteQuestion(id); }

    // Note CRUD
    public int createNote(Note note) { return noteDAO.create(note); }
    public boolean updateNote(Note note) { return noteDAO.update(note); }
    public boolean deleteNote(int id) { return noteDAO.delete(id); }

    // Application & User Management
    public List<Application> getAllApplications() { return applicationDAO.getAllApplications(); }
    public boolean updateApplicationStatus(int id, String status) { return applicationDAO.updateStatus(id, status); }
    public List<User> getAllUsers() { return userDAO.getAllUsers(); }
}
