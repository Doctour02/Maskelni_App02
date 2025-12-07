package com.example.fitnessapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.fitnessapp.model.Exercice;

public class ExerciceDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercice_detail);

        // ✅ IDs CORRECTS pour correspondre au XML
        TextView name = findViewById(R.id.exerciseTitleTextView);
        ImageView image = findViewById(R.id.exerciseImageView);
        TextView description = findViewById(R.id.descriptionTextView);
        TextView instructions = findViewById(R.id.instructionsTextView);
        TextView muscleBadge = findViewById(R.id.muscleBadgeTextView);
        Button startButton = findViewById(R.id.startButton);

        // Récupérer l'exercice depuis l'Intent
        Exercice exercice = (Exercice) getIntent().getSerializableExtra("EXERCICE_OBJECT");

        if (exercice != null) {
            name.setText(exercice.getName());
            description.setText(exercice.getDescription());
            instructions.setText(exercice.getInstructions());
            muscleBadge.setText(exercice.getMuscleGroup());
            setTitle(exercice.getName());

            // Charger l'image
            int imageResId = getResources().getIdentifier(
                    exercice.getImageName(),
                    "drawable",
                    getPackageName()
            );

            if (imageResId != 0) {
                image.setImageResource(imageResId);
            }

            // Action du bouton "Commencer"
            startButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Toast.makeText(ExerciceDetailActivity.this,
                            "Démarrage de l'exercice : " + exercice.getName(),
                            Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}