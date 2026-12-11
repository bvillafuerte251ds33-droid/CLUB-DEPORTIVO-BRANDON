package com.clubdeportivo.app.data.security;

import com.clubdeportivo.app.DatabaseHelper;

/** Utilidad de hash PBKDF2 usada por el almacenamiento de credenciales. */
public final class PasswordUtils {
    private PasswordUtils() {}
    public static String hash(String password) { return DatabaseHelper.hash(password); }
    public static boolean verify(String password,String encodedHash) { return DatabaseHelper.verifyPassword(password,encodedHash); }
}
