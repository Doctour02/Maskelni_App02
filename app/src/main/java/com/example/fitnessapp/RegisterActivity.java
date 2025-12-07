package com.example.fitnessapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.example.fitnessapp.data.AppDatabase;
import com.example.fitnessapp.model.UserEntity;

public class RegisterActivity extends AppCompatActivity {

    private EditText nameEditText, emailEditText, passwordEditText;
    private Button registerButton;
    private TextView loginTextView;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        // ✅ IDs CORRECTS
        nameEditText = findViewById(R.id.nameEditText);
        emailEditText = findViewById(R.id.emailEditText);
        passwordEditText = findViewById(R.id.passwordEditText);
        registerButton = findViewById(R.id.registerButton);
        loginTextView = findViewById(R.id.loginTextView);

        db = AppDatabase.getInstance(this);

        // Clic sur "S'inscrire"
        registerButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEditText.getText().toString().trim();
                String email = emailEditText.getText().toString().trim();
                String password = passwordEditText.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(RegisterActivity.this,
                            "Veuillez remplir tous les champs",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                if (password.length() < 6) {
                    Toast.makeText(RegisterActivity.this,
                            "Le mot de passe doit contenir au moins 6 caractères",
                            Toast.LENGTH_SHORT).show();
                    return;
                }

                // Inscription en arrière-plan
                UserEntity newUser = new UserEntity(name, email, password);
                new RegisterTask().execute(newUser);
            }
        });

        // Clic sur "Se connecter"
        loginTextView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Retour à LoginActivity
            }
        });
    }

    private class RegisterTask extends AsyncTask<UserEntity, Void, Long> {
        @Override
        protected Long doInBackground(UserEntity... users) {
            return db.userDao().insert(users[0]);
        }

        @Override
        protected void onPostExecute(Long userId) {
            if (userId > 0) {
                Toast.makeText(RegisterActivity.this,
                        "Inscription réussie ! Vous pouvez vous connecter",
                        Toast.LENGTH_SHORT).show();
                finish(); // Retour à LoginActivity
            } else {
                Toast.makeText(RegisterActivity.this,
                        "Erreur lors de l'inscription. Cet email existe peut-être déjà.",
                        Toast.LENGTH_SHORT).show();
            }
        }
    }
}