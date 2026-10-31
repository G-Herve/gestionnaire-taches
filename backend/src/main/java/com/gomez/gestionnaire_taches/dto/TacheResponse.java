package com.gomez.gestionnaire_taches.dto;

import java.time.LocalDateTime;

public record TacheResponse(Long Id, String titre, String description,
                            String statut , LocalDateTime dateCreation, Long utilisateurId) {
}
