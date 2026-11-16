package com.gomez.gestionnaire_taches.controller;

import com.gomez.gestionnaire_taches.dto.StatutRequest;
import com.gomez.gestionnaire_taches.dto.TacheModificationRequest;
import com.gomez.gestionnaire_taches.dto.TacheRequest;
import com.gomez.gestionnaire_taches.dto.TacheResponse;
import com.gomez.gestionnaire_taches.service.TacheService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/taches")
public class TacheController {

    private final TacheService tacheService;

    public TacheController(TacheService tacheService) {
        this.tacheService = tacheService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TacheResponse creer(@RequestBody @Valid TacheRequest request) {
        return tacheService.creer(request);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TacheResponse> getTaches() {
        return  tacheService.lister();
    }

    @PatchMapping("/{id}/statut")
    public TacheResponse changerStatut(@PathVariable Long id, @Valid @RequestBody StatutRequest request) {
        return tacheService.changerStatut(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTache(@PathVariable Long id) {
        tacheService.supprimer(id);
    }

    @PutMapping("/{id}")
    public TacheResponse updater(@PathVariable Long id, @Valid @RequestBody TacheModificationRequest request) {
        return tacheService.modifier(id, request);
    }

}
