package com.careerforge.service;

import com.careerforge.model.Company;
import com.careerforge.repository.CompanyDAO;

import java.util.List;

public class CompanyService {
    private final CompanyDAO companyDAO = new CompanyDAO();

    public List<Company> getAllCompanies() {
        return companyDAO.findAll();
    }

    public Company getCompanyDetails(int id) {
        return companyDAO.findById(id);
    }
}
