package com.gomez.gestionnaire_taches.repository;

import com.gomez.gestionnaire_taches.model.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, Long> {
    Boolean existsByemail(String email);
}
