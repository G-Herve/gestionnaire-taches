package com.gomez.gestionnaire_taches.controller;

import com.gomez.gestionnaire_taches.dto.UtilisateurRequest;
import com.gomez.gestionnaire_taches.dto.UtilisateurResponse;
import com.gomez.gestionnaire_taches.service.UtilisateurService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    public UtilisateurController(UtilisateurService utilisateurService) {
        this.utilisateurService =  utilisateurService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UtilisateurResponse creer(@RequestBody @Valid UtilisateurRequest request) {
        return utilisateurService.creer(request);
    }
}
