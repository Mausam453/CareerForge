package com.careerforge.config;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private static final Properties properties = new Properties();

    static {
        loadConfig();
    }

    private static void loadConfig() {
        File configFile = new File("config.properties");
        if (!configFile.exists()) {
            configFile = new File("backend/config.properties");
        }
        if (configFile.exists()) {
            try (InputStream input = new FileInputStream(configFile)) {
                properties.load(input);
                System.out.println("[AppConfig] Loaded configuration from: " + configFile.getAbsolutePath());
            } catch (Exception e) {
                System.err.println("[AppConfig] Error loading config.properties: " + e.getMessage());
            }
        } else {
            System.out.println("[AppConfig] config.properties not found, using defaults.");
        }
    }

    public static String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static int getInt(String key, int defaultValue) {
        String val = properties.getProperty(key);
        if (val == null) return defaultValue;
        try {
            return Integer.parseInt(val.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static int getServerPort() {
        return getInt("server.port", 8080);
    }

    public static String getStaticDir() {
        return get("server.staticDir", "../frontend");
    }

    public static String getDbType() {
        return get("db.type", "auto");
    }

    public static String getMysqlHost() {
        return get("db.mysql.host", "localhost");
    }

    public static int getMysqlPort() {
        return getInt("db.mysql.port", 3306);
    }

    public static String getMysqlDatabase() {
        return get("db.mysql.database", "careerforge");
    }

    public static String getMysqlUser() {
        return get("db.mysql.user", "root");
    }

    public static String getMysqlPassword() {
        return get("db.mysql.password", "root");
    }

    public static String getEmbeddedPath() {
        return get("db.embedded.path", "./careerforge_data");
    }
}
