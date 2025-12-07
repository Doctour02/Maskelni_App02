package com.example.fitnessapp.data;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.example.fitnessapp.model.UserEntity;

@Database(entities = {UserEntity.class}, version = 1, exportSchema = false)
public abstract class AppDatabase extends RoomDatabase {

    // Référence à l'interface UserDao
    public abstract UserDao userDao();

    // Instance singleton de la base de données
    private static AppDatabase INSTANCE;

    /**
     * Méthode getInstance pour créer ou récupérer l'instance de la base de données
     */
    public static AppDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "fitness_database"
                            )
                            .fallbackToDestructiveMigration() // Permet de recréer la BD si version change
                            .build();
                }
            }
        }
        return INSTANCE;
    }
}