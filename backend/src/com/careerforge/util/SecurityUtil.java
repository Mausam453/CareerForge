package com.careerforge.util;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class SecurityUtil {

    private static final String SECRET_KEY = "CareerForgePlacementPortalSuperSecretKeyForTokenSigning2026";
    private static final SecureRandom RANDOM = new SecureRandom();

    public static String generateSalt() {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        return bytesToHex(salt);
    }

    public static String hashPassword(String password, String salt) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt.getBytes(StandardCharsets.UTF_8));
            byte[] hashed = md.digest(password.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hashed);
        } catch (Exception e) {
            throw new RuntimeException("Error hashing password", e);
        }
    }

    public static boolean verifyPassword(String password, String salt, String expectedHash) {
        String computed = hashPassword(password, salt);
        return computed.equalsIgnoreCase(expectedHash);
    }

    public static String generateToken(int userId, String email, String role) {
        long expiry = System.currentTimeMillis() + (7L * 24 * 60 * 60 * 1000); // 7 days
        String payload = userId + ":" + email + ":" + role + ":" + expiry;
        String encodedPayload = Base64.getUrlEncoder().withoutPadding().encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        String signature = sign(encodedPayload);
        return encodedPayload + "." + signature;
    }

    public static TokenData validateToken(String token) {
        if (token == null || !token.contains(".")) {
            return null;
        }
        String[] parts = token.split("\\.");
        if (parts.length != 2) {
            return null;
        }
        String encodedPayload = parts[0];
        String providedSignature = parts[1];

        String expectedSignature = sign(encodedPayload);
        if (!expectedSignature.equals(providedSignature)) {
            return null;
        }

        try {
            String payload = new String(Base64.getUrlDecoder().decode(encodedPayload), StandardCharsets.UTF_8);
            String[] fields = payload.split(":");
            if (fields.length < 4) {
                return null;
            }
            int userId = Integer.parseInt(fields[0]);
            String email = fields[1];
            String role = fields[2];
            long expiry = Long.parseLong(fields[3]);

            if (System.currentTimeMillis() > expiry) {
                return null; // Expired
            }
            return new TokenData(userId, email, role);
        } catch (Exception e) {
            return null;
        }
    }

    private static String sign(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey = new SecretKeySpec(SECRET_KEY.getBytes(StandardCharsets.UTF_8), "HmacSHA256");
            mac.init(secretKey);
            byte[] hmac = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));
            return Base64.getUrlEncoder().withoutPadding().encodeToString(hmac);
        } catch (Exception e) {
            throw new RuntimeException("Error calculating HMAC", e);
        }
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

    public static class TokenData {
        public final int userId;
        public final String email;
        public final String role;

        public TokenData(int userId, String email, String role) {
            this.userId = userId;
            this.email = email;
            this.role = role;
        }
    }

    public static void main(String[] args) {
        String salt = "c4ca4238a0b923820dcc509a6f75849b";
        System.out.println("Admin Hash: " + hashPassword("Admin@123", salt));
        System.out.println("Student Hash: " + hashPassword("Student@123", salt));
    }
}
