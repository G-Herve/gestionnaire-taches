package com.gomez.gestionnaire_taches.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TacheModificationRequest(
        @NotBlank @Size(max = 150) String titre,
        String description,
        @NotNull Long utilisateurId
) {
}
