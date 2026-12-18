package com.careerforge.repository;

import com.careerforge.config.DatabaseConfig;
import com.careerforge.model.Company;
import com.careerforge.model.CompanyEligibility;
import com.careerforge.model.CompanyExamPattern;
import com.careerforge.model.CompanyHiringProcess;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CompanyDAO {

    public List<Company> findAll() {
        List<Company> list = new ArrayList<>();
        String sql = "SELECT c.*, (SELECT COUNT(*) FROM jobs j WHERE j.company_id = c.id AND j.status = 'ACTIVE') AS job_count " +
                     "FROM companies c ORDER BY c.name ASC";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                Company c = mapCompany(rs);
                c.setActiveJobCount(rs.getInt("job_count"));
                list.add(c);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public Company findById(int id) {
        String sql = "SELECT c.*, (SELECT COUNT(*) FROM jobs j WHERE j.company_id = c.id AND j.status = 'ACTIVE') AS job_count " +
                     "FROM companies c WHERE c.id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Company c = mapCompany(rs);
                    c.setActiveJobCount(rs.getInt("job_count"));
                    c.setHiringProcess(getHiringProcess(conn, id));
                    c.setExamPattern(getExamPattern(conn, id));
                    c.setEligibility(getEligibility(conn, id));
                    return c;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public int create(Company c) {
        String sql = "INSERT INTO companies (name, logo_url, industry, website, careers_url, description, headquarters) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getLogoUrl());
            ps.setString(3, c.getIndustry());
            ps.setString(4, c.getWebsite());
            ps.setString(5, c.getCareersUrl());
            ps.setString(6, c.getDescription());
            ps.setString(7, c.getHeadquarters());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    c.setId(id);
                    return id;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }

    public boolean update(Company c) {
        String sql = "UPDATE companies SET name = ?, logo_url = ?, industry = ?, website = ?, careers_url = ?, description = ?, headquarters = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getName());
            ps.setString(2, c.getLogoUrl());
            ps.setString(3, c.getIndustry());
            ps.setString(4, c.getWebsite());
            ps.setString(5, c.getCareersUrl());
            ps.setString(6, c.getDescription());
            ps.setString(7, c.getHeadquarters());
            ps.setInt(8, c.getId());
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean delete(int id) {
        String sql = "DELETE FROM companies WHERE id = ?";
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
        String sql = "SELECT COUNT(*) FROM companies";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    private List<CompanyHiringProcess> getHiringProcess(Connection conn, int companyId) {
        List<CompanyHiringProcess> list = new ArrayList<>();
        String sql = "SELECT * FROM company_hiring_process WHERE company_id = ? ORDER BY round_number ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, companyId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CompanyHiringProcess p = new CompanyHiringProcess();
                    p.setId(rs.getInt("id"));
                    p.setCompanyId(rs.getInt("company_id"));
                    p.setRoundNumber(rs.getInt("round_number"));
                    p.setRoundName(rs.getString("round_name"));
                    p.setRoundType(rs.getString("round_type"));
                    p.setDescription(rs.getString("description"));
                    list.add(p);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private List<CompanyExamPattern> getExamPattern(Connection conn, int companyId) {
        List<CompanyExamPattern> list = new ArrayList<>();
        String sql = "SELECT * FROM company_exam_pattern WHERE company_id = ? ORDER BY id ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, companyId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CompanyExamPattern ep = new CompanyExamPattern();
                    ep.setId(rs.getInt("id"));
                    ep.setCompanyId(rs.getInt("company_id"));
                    ep.setSectionName(rs.getString("section_name"));
                    ep.setQuestionCount(rs.getInt("question_count"));
                    ep.setDurationMinutes(rs.getInt("duration_minutes"));
                    ep.setMarks(rs.getInt("marks"));
                    ep.setNegativeMarking(rs.getString("negative_marking"));
                    ep.setDifficulty(rs.getString("difficulty"));
                    list.add(ep);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private List<CompanyEligibility> getEligibility(Connection conn, int companyId) {
        List<CompanyEligibility> list = new ArrayList<>();
        String sql = "SELECT * FROM company_eligibility WHERE company_id = ? ORDER BY id ASC";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, companyId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    CompanyEligibility el = new CompanyEligibility();
                    el.setId(rs.getInt("id"));
                    el.setCompanyId(rs.getInt("company_id"));
                    el.setDegree(rs.getString("degree"));
                    el.setBranch(rs.getString("branch"));
                    el.setBatch(rs.getString("batch"));
                    el.setMinCgpa(rs.getString("min_cgpa"));
                    el.setMaxBacklogs(rs.getString("max_backlogs"));
                    el.setGapCriteria(rs.getString("gap_criteria"));
                    list.add(el);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    private Company mapCompany(ResultSet rs) throws Exception {
        Company c = new Company();
        c.setId(rs.getInt("id"));
        c.setName(rs.getString("name"));
        c.setLogoUrl(rs.getString("logo_url"));
        c.setIndustry(rs.getString("industry"));
        c.setWebsite(rs.getString("website"));
        c.setCareersUrl(rs.getString("careers_url"));
        c.setDescription(rs.getString("description"));
        c.setHeadquarters(rs.getString("headquarters"));
        c.setCreatedAt(rs.getTimestamp("created_at"));
        return c;
    }
}
