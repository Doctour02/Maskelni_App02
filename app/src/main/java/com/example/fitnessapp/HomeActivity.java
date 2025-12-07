package com.example.fitnessapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        // ✅ IDs CORRECTS pour correspondre au nouveau XML
        LinearLayout chestCard = findViewById(R.id.chestCard);
        LinearLayout armsCard = findViewById(R.id.armsCard);
        LinearLayout backCard = findViewById(R.id.backCard);
        LinearLayout legsCard = findViewById(R.id.legsCard);

        // Clic sur CHEST
        chestCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchExerciceList("Chest");
            }
        });

        // Clic sur ARMS
        armsCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchExerciceList("Arms");
            }
        });

        // Clic sur BACK
        backCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchExerciceList("Back");
            }
        });

        // Clic sur LEGS
        legsCard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                launchExerciceList("Legs");
            }
        });
    }

    private void launchExerciceList(String muscleGroup) {
        Intent intent = new Intent(HomeActivity.this, ExerciceListActivity.class);
        intent.putExtra("MUSCLE_GROUP", muscleGroup);
        startActivity(intent);
    }
}