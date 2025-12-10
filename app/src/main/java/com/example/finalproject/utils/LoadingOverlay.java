package com.example.finalproject.utils;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.example.finalproject.R;

public class LoadingOverlay {

    private static View overlayView = null;

    public static void show(Activity activity) {

        // kalau sudah ada overlay, jangan buat ulang
        if (overlayView != null && overlayView.getParent() != null) {
            overlayView.setVisibility(View.VISIBLE);
            return;
        }

        // inflate layout
        overlayView = LayoutInflater.from(activity)
                .inflate(R.layout.view_loading_overlay, null);

        // ambil root dari activity
        ViewGroup root = activity.findViewById(android.R.id.content);

        // tambahkan overlay
        root.addView(overlayView);
    }

    public static void hide() {
        if (overlayView != null) {
            overlayView.setVisibility(View.GONE);
        }
    }
}
