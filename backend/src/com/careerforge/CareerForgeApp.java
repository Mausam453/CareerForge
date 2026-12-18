package com.careerforge;

import com.careerforge.config.AppConfig;
import com.careerforge.config.DatabaseConfig;
import com.careerforge.controller.AdminController;
import com.careerforge.controller.AuthController;
import com.careerforge.controller.CompanyController;
import com.careerforge.controller.DashboardController;
import com.careerforge.controller.DsaController;
import com.careerforge.controller.JobController;
import com.careerforge.controller.PracticeController;
import com.careerforge.controller.PreparationController;
import com.careerforge.controller.StaticFileHandler;
import com.sun.net.httpserver.HttpServer;

import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

public class CareerForgeApp {

    public static void main(String[] args) {
        System.out.println("==================================================================");
        System.out.println("   CAREERFORGE - Full-Stack Job Portal & Placement Platform       ");
        System.out.println("==================================================================");

        try {
            // 1. Initialize Database & Seed data if necessary
            DatabaseConfig.initialize();
            System.out.println("[CareerForge] Active Database Engine: " + DatabaseConfig.getActiveEngineName());

            // 2. Start HTTP Server
            int port = AppConfig.getServerPort();
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);

            // Register API Controllers
            server.createContext("/api/auth", new AuthController());
            server.createContext("/api/jobs", new JobController());
            server.createContext("/api/companies", new CompanyController());
            server.createContext("/api/prep", new PreparationController());
            server.createContext("/api/dsa", new DsaController());
            server.createContext("/api/practice", new PracticeController());
            server.createContext("/api/dashboard", new DashboardController());
            server.createContext("/api/admin", new AdminController());

            // Register Static File Handler for Vanilla HTML/CSS/JS frontend
            server.createContext("/", new StaticFileHandler());

            // Thread pool for concurrent requests
            server.setExecutor(Executors.newFixedThreadPool(16));
            server.start();

            System.out.println("------------------------------------------------------------------");
            System.out.println(" Server successfully running at: http://localhost:" + port);
            System.out.println(" Home Page:                      http://localhost:" + port + "/");
            System.out.println(" Jobs Portal:                    http://localhost:" + port + "/jobs.html");
            System.out.println(" Placement Preparation:          http://localhost:" + port + "/preparation.html");
            System.out.println(" DSA Sheet:                      http://localhost:" + port + "/dsa.html");
            System.out.println(" Company Hiring Guides:          http://localhost:" + port + "/companies.html");
            System.out.println(" Practice Tests:                 http://localhost:" + port + "/practice.html");
            System.out.println(" Student Dashboard:              http://localhost:" + port + "/dashboard.html");
            System.out.println(" Admin Panel:                    http://localhost:" + port + "/admin.html");
            System.out.println("------------------------------------------------------------------");
            System.out.println(" Demo Student Account:  student@careerforge.com / Student@123");
            System.out.println(" Demo Admin Account:    admin@careerforge.com   / Admin@123");
            System.out.println("==================================================================");

        } catch (Exception e) {
            System.err.println("[CareerForge] Fatal error starting server: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
