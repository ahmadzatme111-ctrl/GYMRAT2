package com.example.gymrat.data;

import android.content.Context;
import android.content.SharedPreferences;

public class AuthManager {
    private static final String PREF_NAME = "gymrat_auth_prefs";
    private static final String KEY_CURRENT_USER = "current_user_username";
    private static final String PREFIX_USER_PASS = "user_pass_";

    private final SharedPreferences prefs;

    public AuthManager(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
    }

    public boolean register(String username, String password) {
        if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()) {
            return false;
        }
        String cleanUser = username.trim().toLowerCase();
        if (prefs.contains(PREFIX_USER_PASS + cleanUser)) {
            return false; // User already exists
        }
        prefs.edit()
                .putString(PREFIX_USER_PASS + cleanUser, password)
                .putString(KEY_CURRENT_USER, cleanUser)
                .apply();
        return true;
    }

    public boolean login(String username, String password) {
        if (username == null || password == null) return false;
        String cleanUser = username.trim().toLowerCase();
        String storedPass = prefs.getString(PREFIX_USER_PASS + cleanUser, null);
        if (storedPass != null && storedPass.equals(password)) {
            prefs.edit().putString(KEY_CURRENT_USER, cleanUser).apply();
            return true;
        }
        return false;
    }

    public boolean isLoggedIn() {
        return getCurrentUser() != null;
    }

    public String getCurrentUser() {
        return prefs.getString(KEY_CURRENT_USER, null);
    }

    public void logout() {
        prefs.edit().remove(KEY_CURRENT_USER).apply();
    }
}
