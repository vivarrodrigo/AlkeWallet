package com.alke.wallet;

import java.security.MessageDigest;

/*
 * la clase PasswordUtils maneja la seguridad de las claves del usuario con hash
 */

public class PasswordUtils {

    public static String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");//agrega funcion de seguridad
            byte[] hash = md.digest(password.getBytes());

            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();

        } catch (Exception e) {
            throw new RuntimeException("Error al hashear contraseña");
        }
    }
}
