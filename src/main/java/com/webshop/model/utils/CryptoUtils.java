package com.webshop.model.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class CryptoUtils {
    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    /**
     * Hashes a password using BCrypt.
     *
     * @param password the password to hash
     * @return a BCrypt hashed password
     */
    public static String hashPassword(String password) {
        return encoder.encode(password);
    }

    /**
     * Verifies a password against a stored hash.
     *
     * @param password the password to verify
     * @param storedHash the stored hash
     * @return true if the password matches the hash, false otherwise
     */
    public static boolean verifyPassword(String password, String storedHash) {
        return encoder.matches(password, storedHash);
    }
}
