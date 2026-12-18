package com.careerforge.config;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConfig {

    private static String activeJdbcUrl;
    private static String activeDbUser;
    private static String activeDbPassword;
    private static String activeEngineName = "UNKNOWN";
    private static boolean initialized = false;

    public static synchronized void initialize() {
        if (initialized) return;

        String dbType = AppConfig.getDbType().trim().toLowerCase();

        if ("mysql".equals(dbType)) {
            if (tryMysql()) {
                System.out.println("[Database] Successfully connected to MySQL Server.");
            } else {
                throw new RuntimeException("Strict MySQL mode was configured, but MySQL connection failed!");
            }
        } else if ("embedded".equals(dbType)) {
            initEmbedded();
        } else {
            // "auto" mode: Attempt MySQL first, seamlessly fall back to embedded
            System.out.println("[Database] Auto-detection mode: Attempting connection to MySQL...");
            if (tryMysql()) {
                System.out.println("[Database] Successfully connected to MySQL Server!");
            } else {
                System.out.println("[Database] MySQL Server connection not available or credentials declined.");
                System.out.println("[Database] Seamlessly activating Embedded SQL Engine (Zero-setup mode)...");
                initEmbedded();
            }
        }

        initialized = true;
        // Run schema and sample data initialization if tables don't exist
        setupDatabaseSchemaAndData();
    }

    private static boolean tryMysql() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String host = AppConfig.getMysqlHost();
            int port = AppConfig.getMysqlPort();
            String db = AppConfig.getMysqlDatabase();
            String user = AppConfig.getMysqlUser();
            String pass = AppConfig.getMysqlPassword();

            // First connect without specific database to create it if it doesn't exist
            String serverUrl = "jdbc:mysql://" + host + ":" + port + "/?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
            try (Connection conn = DriverManager.getConnection(serverUrl, user, pass);
                 Statement stmt = conn.createStatement()) {
                stmt.executeUpdate("CREATE DATABASE IF NOT EXISTS " + db);
            }

            String fullUrl = "jdbc:mysql://" + host + ":" + port + "/" + db + "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
            try (Connection conn = DriverManager.getConnection(fullUrl, user, pass)) {
                if (conn.isValid(3)) {
                    activeJdbcUrl = fullUrl;
                    activeDbUser = user;
                    activeDbPassword = pass;
                    activeEngineName = "MySQL 8.0 (" + host + ":" + port + "/" + db + ")";
                    return true;
                }
            }
        } catch (Exception e) {
            System.out.println("[Database] MySQL check failed: " + e.getMessage());
        }
        return false;
    }

    private static void initEmbedded() {
        try {
            Class.forName("org.h2.Driver");
            String path = AppConfig.getEmbeddedPath();
            // MySQL compatibility mode with lower-case table names and standard keywords
            activeJdbcUrl = "jdbc:h2:" + path + ";MODE=MySQL;DATABASE_TO_LOWER=TRUE;CASE_INSENSITIVE_IDENTIFIERS=TRUE";
            activeDbUser = "sa";
            activeDbPassword = "";
            activeEngineName = "Embedded SQL Engine (H2 MySQL-Compatible)";

            try (Connection conn = DriverManager.getConnection(activeJdbcUrl, activeDbUser, activeDbPassword)) {
                if (conn.isValid(3)) {
                    System.out.println("[Database] Embedded SQL storage initialized at: " + path);
                }
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to initialize embedded database engine: " + e.getMessage(), e);
        }
    }

    public static Connection getConnection() throws SQLException {
        if (!initialized) {
            initialize();
        }
        return DriverManager.getConnection(activeJdbcUrl, activeDbUser, activeDbPassword);
    }

    public static String getActiveEngineName() {
        return activeEngineName;
    }

    private static void setupDatabaseSchemaAndData() {
        try (Connection conn = getConnection()) {
            boolean tablesExist = false;
            try (Statement stmt = conn.createStatement()) {
                try (ResultSet rs = stmt.executeQuery("SELECT count(*) FROM users")) {
                    if (rs.next()) {
                        int count = rs.getInt(1);
                        if (count > 0) {
                            tablesExist = true;
                            System.out.println("[Database] Database already populated with " + count + " users.");
                        }
                    }
                }
            } catch (SQLException e) {
                // Table doesn't exist yet
                tablesExist = false;
            }

            if (!tablesExist) {
                System.out.println("[Database] Initializing tables from schema.sql...");
                executeSqlScript(conn, "database/schema.sql");
                System.out.println("[Database] Seeding realistic sample data from sample-data.sql...");
                executeSqlScript(conn, "database/sample-data.sql");
                System.out.println("[Database] Seeding completed successfully!");
            }
        } catch (Exception e) {
            System.err.println("[Database] Error checking or seeding database: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void executeSqlScript(Connection conn, String relativePath) {
        File scriptFile = new File(relativePath);
        if (!scriptFile.exists()) {
            scriptFile = new File("../" + relativePath);
        }
        if (!scriptFile.exists()) {
            scriptFile = new File("careerforge/" + relativePath);
        }

        if (!scriptFile.exists()) {
            System.err.println("[Database] SQL script not found: " + relativePath);
            return;
        }

        try (FileReader reader = new FileReader(scriptFile)) {
            org.h2.tools.RunScript.execute(conn, reader);
            System.out.println("[Database] Successfully executed: " + scriptFile.getName());
        } catch (Exception e) {
            System.err.println("[Database] Failed executing script " + relativePath + ": " + e.getMessage());
        }
    }
}
