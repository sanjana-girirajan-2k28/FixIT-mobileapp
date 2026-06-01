package com.fixit.app;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.fixit.app.databinding.ActivityLoginBinding;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {
    private ActivityLoginBinding b;
    private FirebaseAuth auth;
    private boolean signupMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        auth = FirebaseAuth.getInstance();
        if (auth.getCurrentUser() != null) {
            goToMain();
            return;
        }

        b.btnSubmit.setOnClickListener(v -> submit());
        b.btnToggle.setOnClickListener(v -> toggleMode());
        b.btnGuest.setOnClickListener(v -> goToMain());
    }

    private void toggleMode() {
        signupMode = !signupMode;
        b.title.setText(signupMode ? "Create your account" : "Welcome back");
        b.subtitle.setText(signupMode
                ? "Start solving IT issues faster, today."
                : "Sign in to track and sync your tickets.");
        b.btnSubmit.setText(signupMode ? "Create account" : "Sign in");
        b.btnToggle.setText(signupMode
                ? "Already have an account? Sign in"
                : "New here? Create an account");
        b.tilName.setVisibility(signupMode ? View.VISIBLE : View.GONE);
    }

    private void submit() {
        String email = b.etEmail.getText().toString().trim();
        String password = b.etPassword.getText().toString();
        if (TextUtils.isEmpty(email) || TextUtils.isEmpty(password)) {
            toast("Please fill in all fields");
            return;
        }
        b.btnSubmit.setEnabled(false);
        if (signupMode) {
            auth.createUserWithEmailAndPassword(email, password)
                    .addOnCompleteListener(t -> {
                        b.btnSubmit.setEnabled(true);
                        if (t.isSuccessful()) goToMain();
                        else toast(t.getException() != null ? t.getException().getMessage() : "Signup failed");
                    });
        } else {
            auth.signInWithEmailAndPassword(email, password)
                    .addOnCompleteListener(t -> {
                        b.btnSubmit.setEnabled(true);
                        if (t.isSuccessful()) goToMain();
                        else toast(t.getException() != null ? t.getException().getMessage() : "Login failed");
                    });
        }
    }

    private void goToMain() {
        startActivity(new Intent(this, MainActivity.class));
        finish();
    }

    private void toast(String s) {
        Toast.makeText(this, s, Toast.LENGTH_SHORT).show();
    }
}
