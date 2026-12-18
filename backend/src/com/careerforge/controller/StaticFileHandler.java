package com.careerforge.controller;

import com.careerforge.config.AppConfig;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;

public class StaticFileHandler implements HttpHandler {
    private final String baseDir;

    public StaticFileHandler() {
        String configured = AppConfig.getStaticDir();
        File f = new File(configured);
        if (!f.exists()) {
            f = new File("frontend");
        }
        if (!f.exists()) {
            f = new File("../frontend");
        }
        if (!f.exists()) {
            f = new File("careerforge/frontend");
        }
        this.baseDir = f.getAbsolutePath();
        System.out.println("[StaticServer] Serving static frontend from: " + this.baseDir);
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        if (path == null || path.isEmpty() || "/".equals(path)) {
            path = "/index.html";
        }

        // Prevent directory traversal attacks
        if (path.contains("..")) {
            send404(exchange);
            return;
        }

        File target = new File(baseDir + path);
        if (!target.exists() || target.isDirectory()) {
            // Check if it's a known page without .html extension
            File htmlTarget = new File(baseDir + path + ".html");
            if (htmlTarget.exists() && htmlTarget.isFile()) {
                target = htmlTarget;
            } else {
                send404(exchange);
                return;
            }
        }

        String mime = getMimeType(target.getName());
        exchange.getResponseHeaders().set("Content-Type", mime);
        exchange.sendResponseHeaders(200, target.length());

        try (FileInputStream fis = new FileInputStream(target);
             OutputStream os = exchange.getResponseBody()) {
            byte[] buffer = new byte[8192];
            int count;
            while ((count = fis.read(buffer)) != -1) {
                os.write(buffer, 0, count);
            }
        }
    }

    private void send404(HttpExchange exchange) throws IOException {
        byte[] msg = "404 Not Found - CareerForge Portal".getBytes();
        exchange.getResponseHeaders().set("Content-Type", "text/plain");
        exchange.sendResponseHeaders(404, msg.length);
        try (OutputStream os = exchange.getResponseBody()) {
            os.write(msg);
        }
    }

    private String getMimeType(String filename) {
        String lower = filename.toLowerCase();
        if (lower.endsWith(".html") || lower.endsWith(".htm")) return "text/html; charset=UTF-8";
        if (lower.endsWith(".css")) return "text/css; charset=UTF-8";
        if (lower.endsWith(".js")) return "application/javascript; charset=UTF-8";
        if (lower.endsWith(".json")) return "application/json; charset=UTF-8";
        if (lower.endsWith(".png")) return "image/png";
        if (lower.endsWith(".jpg") || lower.endsWith(".jpeg")) return "image/jpeg";
        if (lower.endsWith(".svg")) return "image/svg+xml";
        if (lower.endsWith(".ico")) return "image/x-icon";
        if (lower.endsWith(".woff2")) return "font/woff2";
        if (lower.endsWith(".woff")) return "font/woff";
        if (lower.endsWith(".ttf")) return "font/ttf";
        return "application/octet-stream";
    }
}
