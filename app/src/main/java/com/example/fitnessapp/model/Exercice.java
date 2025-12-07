package com.example.fitnessapp.model;

import java.io.Serializable;

/**
 * Modèle représentant un exercice de fitness
 * Implémente Serializable pour pouvoir être passé entre Activities via Intent
 */
public class Exercice implements Serializable {

    private int id;
    private String name;
    private String muscleGroup;
    private String description;
    private String instructions;
    private String imageName;

    /**
     * Constructeur complet
     */
    public Exercice(int id, String name, String muscleGroup, String description,
                    String instructions, String imageName) {
        this.id = id;
        this.name = name;
        this.muscleGroup = muscleGroup;
        this.description = description;
        this.instructions = instructions;
        this.imageName = imageName;
    }

    // Getters et Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMuscleGroup() {
        return muscleGroup;
    }

    public void setMuscleGroup(String muscleGroup) {
        this.muscleGroup = muscleGroup;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getInstructions() {
        return instructions;
    }

    public void setInstructions(String instructions) {
        this.instructions = instructions;
    }

    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }
}