package com.example.finalproject.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;   // 👈 ADDED
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.finalproject.R;
import com.example.finalproject.firebase.AuthManager;
import com.example.finalproject.ui.onboarding.OnboardingActivity;
import com.example.finalproject.utils.LoadingOverlay;
import com.example.finalproject.ui.auth.LoginActivity;   // 👈 ADDED
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;

public class SignupActivity extends AppCompatActivity {

    private AuthManager authManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.auth_signup);

        authManager = new AuthManager();

        EditText etEmail = findViewById(R.id.etSignupEmail);
        EditText etPassword = findViewById(R.id.etSignupPassword);
        EditText etConfirm = findViewById(R.id.etSignupConfirm);
        Button btnSignup = findViewById(R.id.btnSignup);

        // 👇👇👇 ADDED: Go to Login button
        TextView tvGoLogin = findViewById(R.id.tvGoLogin);
        tvGoLogin.setOnClickListener(v ->
                startActivity(new Intent(SignupActivity.this, LoginActivity.class))
        );
        // ☝️ DONE

        btnSignup.setOnClickListener(v -> {

            LoadingOverlay.show(this);

            String email = etEmail.getText().toString().trim();
            String pass = etPassword.getText().toString().trim();
            String confirm = etConfirm.getText().toString().trim();

            if (email.isEmpty() || pass.isEmpty() || confirm.isEmpty()) {
                Toast.makeText(this, "Fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!pass.equals(confirm)) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show();
                return;
            }

            authManager.signup(email, pass, task -> {
                LoadingOverlay.hide();
                if (task.isSuccessful()) {

                    String userId = task.getResult().getUser().getUid();

                    // Go to onboarding
                    startActivity(new Intent(SignupActivity.this, OnboardingActivity.class));
                    finish();

                    FirebaseFirestore db = FirebaseFirestore.getInstance();
                    HashMap<String, Object> data = new HashMap<>();
                    data.put("callName", "");
                    data.put("goal", "");
                    data.put("reminderTime", "");
                    data.put("about", "");
                    data.put("onboardingDone", false);

                    db.collection("users")
                            .document(userId)
                            .set(data);

                } else {
                    Toast.makeText(this,
                            "Signup failed: " + task.getException().getMessage(),
                            Toast.LENGTH_LONG).show();
                }
            });

        });
    }
}
