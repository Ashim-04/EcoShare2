package com.ecoshare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ecoshare.R;
import com.ecoshare.utils.FirebaseManager;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText email = findViewById(R.id.etEmail);
        EditText password = findViewById(R.id.etPassword);
        Button login = findViewById(R.id.btnLogin);
        TextView register = findViewById(R.id.tvGoRegister);

        login.setOnClickListener(v -> FirebaseManager.auth().signInWithEmailAndPassword(
                email.getText().toString().trim(),
                password.getText().toString().trim()
        ).addOnSuccessListener(result -> {
            startActivity(new Intent(this, HomeActivity.class));
            finish();
        }).addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show()));

        register.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
    }
}
