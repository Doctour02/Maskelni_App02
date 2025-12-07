package com.example.fitnessapp.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.example.fitnessapp.model.UserEntity;

/**
 * ATTENTION : Ceci est une INTERFACE, pas une classe !
 * Ne mettez PAS de "public class", utilisez "public interface"
 */
@Dao
public interface UserDao {

    /**
     * Insérer un nouvel utilisateur dans la base de données
     * @return l'ID de l'utilisateur inséré
     */
    @Insert
    long insert(UserEntity user);

    /**
     * Vérifier les identifiants de connexion
     * @return l'utilisateur si trouvé, null sinon
     */
    @Query("SELECT * FROM users WHERE email = :email AND password = :password LIMIT 1")
    UserEntity login(String email, String password);

    /**
     * Récupérer un utilisateur par email
     * @return l'utilisateur si trouvé, null sinon
     */
    @Query("SELECT * FROM users WHERE email = :email LIMIT 1")
    UserEntity getUserByEmail(String email);
}