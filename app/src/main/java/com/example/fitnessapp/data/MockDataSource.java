package com.example.fitnessapp.data;

import com.example.fitnessapp.model.Exercice;
import java.util.ArrayList;
import java.util.List;

public class MockDataSource {

    /**
     * Retourne TOUS les exercices de l'application
     */
    public static List<Exercice> getAllExercices() {
        List<Exercice> exercices = new ArrayList<>();

        // CHEST - Pectoraux
        exercices.add(new Exercice(
                1,
                "Pompes",
                "Chest",
                "Exercice de base pour développer la poitrine et les triceps.",
                "1. Allongez-vous face au sol\n2. Placez vos mains sous les épaules\n3. Gardez le corps droit\n4. Descendez en pliant les coudes\n5. Poussez pour remonter",
                "pompe"
        ));

        exercices.add(new Exercice(
                2,
                "Développé couché",
                "Chest",
                "Exercice roi pour la masse des pectoraux avec barre.",
                "1. Allongez-vous sur un banc plat\n2. Saisissez la barre, mains écartées\n3. Descendez la barre vers la poitrine\n4. Poussez vers le haut\n5. Verrouillez les bras en haut",
                "couche"
        ));

        // ARMS - Bras
        exercices.add(new Exercice(
                3,
                "Flexion des biceps",
                "Arms",
                "Curl avec haltères pour développer les biceps.",
                "1. Debout, haltères dans chaque main\n2. Bras le long du corps\n3. Fléchissez les coudes vers les épaules\n4. Contractez les biceps en haut\n5. Redescendez lentement",
                "biceps_curl"
        ));

        exercices.add(new Exercice(
                4,
                "Extension des triceps",
                "Arms",
                "Exercice d'isolation pour les triceps avec haltère.",
                "1. Asseyez-vous ou restez debout\n2. Tenez un haltère à deux mains\n3. Levez-le au-dessus de la tête\n4. Fléchissez les coudes derrière la tête\n5. Remontez en contractant les triceps",
                "triceps"
        ));

        // BACK - Dos
        exercices.add(new Exercice(
                5,
                "Tirage vertical",
                "Back",
                "Exercice pour élargir le dos et développer les dorsaux.",
                "1. Saisissez la barre en pronation large\n2. Tirez la barre vers la poitrine\n3. Gardez le buste droit\n4. Contractez les omoplates\n5. Revenez lentement en position haute",
                "lat"
        ));

        exercices.add(new Exercice(
                6,
                "Soulevé de terre",
                "Back",
                "Exercice complet pour le dos, les jambes et les fessiers.",
                "1. Pieds écartés largeur d'épaules\n2. Saisissez la barre au sol\n3. Gardez le dos droit\n4. Soulevez en poussant sur les jambes\n5. Redescendez en contrôlant",
                "rowbar"
        ));

        // LEGS - Jambes
        exercices.add(new Exercice(
                7,
                "Squats",
                "Legs",
                "Exercice de base pour développer les cuisses et les fessiers.",
                "1. Pieds écartés largeur d'épaules\n2. Barre sur les épaules\n3. Descendez en fléchissant les genoux\n4. Gardez le dos droit\n5. Remontez en poussant sur les talons",
                "squat"
        ));

        exercices.add(new Exercice(
                8,
                "Fentes",
                "Legs",
                "Exercice unilatéral pour les quadriceps et les fessiers.",
                "1. Debout, pieds joints\n2. Faites un grand pas en avant\n3. Fléchissez les deux genoux à 90°\n4. Le genou arrière frôle le sol\n5. Revenez en position initiale",
                "fenet"
        ));

        return exercices;
    }
}