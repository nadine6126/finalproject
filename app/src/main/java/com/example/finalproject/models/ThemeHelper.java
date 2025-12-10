package com.example.finalproject.models;


import android.content.Context;
import android.content.SharedPreferences;

public class ThemeHelper {

    private static final String PREF_NAME = "app_prefs";
    private static final String KEY_DARK_MODE = "dark_mode";

    public static void setDarkMode(Context ctx, boolean enabled) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean(KEY_DARK_MODE, enabled).apply();
    }

    public static boolean isDarkMode(Context ctx) {
        SharedPreferences prefs = ctx.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_DARK_MODE, false);
    }
}
