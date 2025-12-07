package com.example.fitnessapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.example.fitnessapp.data.MockDataSource;
import com.example.fitnessapp.model.Exercice;

import java.util.ArrayList;
import java.util.List;

public class ExerciceListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercice_list);

        // Récupérer les vues
        TextView muscleTitleTextView = findViewById(R.id.muscleTitleTextView);
        LinearLayout exerciseListLayout = findViewById(R.id.exerciseListLayout);
        LinearLayout headerLayout = findViewById(R.id.headerLayout);

        // Récupérer le groupe musculaire depuis l'Intent
        String muscleGroup = getIntent().getStringExtra("MUSCLE_GROUP");
        if (muscleGroup == null) {
            muscleGroup = "Chest"; // Valeur par défaut
        }

        muscleTitleTextView.setText(muscleGroup.toUpperCase());
        setTitle(muscleGroup);

        // Changer la couleur du header selon le groupe
        int headerColor = getHeaderColor(muscleGroup);
        headerLayout.setBackgroundColor(headerColor);

        // Récupérer tous les exercices
        List<Exercice> allExercices = MockDataSource.getAllExercices();

        // Filtrer par groupe musculaire
        List<Exercice> filteredExercices = new ArrayList<>();
        for (Exercice exercice : allExercices) {
            if (exercice.getMuscleGroup().equalsIgnoreCase(muscleGroup)) {
                filteredExercices.add(exercice);
            }
        }

        // Créer dynamiquement les cartes d'exercices
        for (Exercice exercice : filteredExercices) {
            View exerciceCard = createExerciceCard(exercice);
            exerciseListLayout.addView(exerciceCard);
        }
    }

    private View createExerciceCard(final Exercice exercice) {
        // Créer la carte d'exercice dynamiquement
        LinearLayout card = new LinearLayout(this);
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        cardParams.setMargins(0, 0, 0, dpToPx(12));
        card.setLayoutParams(cardParams);
        card.setOrientation(LinearLayout.HORIZONTAL);
        card.setPadding(dpToPx(16), dpToPx(16), dpToPx(16), dpToPx(16));
        card.setBackgroundResource(R.drawable.card_exercise);
        card.setElevation(dpToPx(2));
        card.setClickable(true);

        // Image de l'exercice
        ImageView imageView = new ImageView(this);
        LinearLayout.LayoutParams imageParams = new LinearLayout.LayoutParams(
                dpToPx(80), dpToPx(80)
        );
        imageView.setLayoutParams(imageParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.setBackgroundResource(R.drawable.card_background);

        // Charger l'image
        int imageResId = getResources().getIdentifier(
                exercice.getImageName(),
                "drawable",
                getPackageName()
        );
        if (imageResId != 0) {
            imageView.setImageResource(imageResId);
        }
        card.addView(imageView);

        // Layout pour le texte
        LinearLayout textLayout = new LinearLayout(this);
        LinearLayout.LayoutParams textParams = new LinearLayout.LayoutParams(
                0, LinearLayout.LayoutParams.WRAP_CONTENT, 1
        );
        textParams.setMargins(dpToPx(16), 0, dpToPx(16), 0);
        textLayout.setLayoutParams(textParams);
        textLayout.setOrientation(LinearLayout.VERTICAL);

        // Titre de l'exercice
        TextView titleText = new TextView(this);
        titleText.setText(exercice.getName());
        titleText.setTextSize(18);
        titleText.setTextColor(0xFF333333);
        titleText.setTypeface(null, android.graphics.Typeface.BOLD);
        textLayout.addView(titleText);

        // Description courte
        TextView descText = new TextView(this);
        descText.setText(exercice.getDescription());
        descText.setTextSize(14);
        descText.setTextColor(0xFF666666);
        descText.setMaxLines(2);
        textLayout.addView(descText);

        card.addView(textLayout);

        // Flèche pour indiquer qu'on peut cliquer
        TextView arrow = new TextView(this);
        arrow.setText("›");
        arrow.setTextSize(32);
        arrow.setTextColor(0xFF2196F3);
        LinearLayout.LayoutParams arrowParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
        );
        arrowParams.gravity = android.view.Gravity.CENTER_VERTICAL;
        arrow.setLayoutParams(arrowParams);
        card.addView(arrow);

        // Clic sur la carte pour ouvrir les détails
        card.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ExerciceListActivity.this, ExerciceDetailActivity.class);
                intent.putExtra("EXERCICE_OBJECT", exercice);
                startActivity(intent);
            }
        });

        return card;
    }

    private int getHeaderColor(String muscleGroup) {
        switch (muscleGroup.toLowerCase()) {
            case "chest": return 0xFF2196F3; // Bleu
            case "arms": return 0xFFFF9800;  // Orange
            case "back": return 0xFF4CAF50;  // Vert
            case "legs": return 0xFFE91E63;  // Rose
            default: return 0xFF2196F3;
        }
    }

    private int dpToPx(int dp) {
        float density = getResources().getDisplayMetrics().density;
        return Math.round(dp * density);
    }
}