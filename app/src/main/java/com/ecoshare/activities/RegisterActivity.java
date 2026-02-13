package com.ecoshare.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.ecoshare.R;
import com.ecoshare.models.User;
import com.ecoshare.utils.FirebaseManager;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        EditText name = findViewById(R.id.etName);
        EditText email = findViewById(R.id.etEmail);
        EditText password = findViewById(R.id.etPassword);
        Button register = findViewById(R.id.btnRegister);

        register.setOnClickListener(v -> FirebaseManager.auth()
                .createUserWithEmailAndPassword(email.getText().toString().trim(), password.getText().toString().trim())
                .addOnSuccessListener(result -> {
                    String uid = result.getUser().getUid();
                    User user = new User(uid, name.getText().toString().trim(), email.getText().toString().trim());
                    FirebaseManager.users().document(uid).set(user)
                            .addOnSuccessListener(unused -> {
                                startActivity(new Intent(this, HomeActivity.class));
                                finish();
                            });
                })
                .addOnFailureListener(e -> Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show()));
    }
}
