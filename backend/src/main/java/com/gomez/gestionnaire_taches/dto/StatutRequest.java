package com.gomez.gestionnaire_taches.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record StatutRequest(
        @NotBlank
        @Pattern(regexp = "A_FAIRE|EN_COURS|TERMINE")
        String statut) {
}
