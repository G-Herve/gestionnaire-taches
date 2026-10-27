package com.gomez.gestionnaire_taches.repository;

import com.gomez.gestionnaire_taches.model.Tache;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TacheRepository extends JpaRepository<Tache, Long> {
}
