package com.gomez.gestionnaire_taches.service;

import com.gomez.gestionnaire_taches.dto.StatutRequest;
import com.gomez.gestionnaire_taches.dto.TacheModificationRequest;
import com.gomez.gestionnaire_taches.dto.TacheResponse;
import com.gomez.gestionnaire_taches.repository.TacheRepository;
import com.gomez.gestionnaire_taches.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import com.gomez.gestionnaire_taches.dto.TacheRequest;
import com.gomez.gestionnaire_taches.exception.ResourceNotFoundException;
import com.gomez.gestionnaire_taches.model.Tache;
import com.gomez.gestionnaire_taches.model.Utilisateur;

import java.util.List;

@Service
public class TacheService {

    private final TacheRepository tacheRepository;
    private final UtilisateurRepository utilisateurRepository;

    public TacheService(TacheRepository tacheRepository,
                        UtilisateurRepository utilisateurRepository) {
        this.tacheRepository = tacheRepository;
        this.utilisateurRepository = utilisateurRepository;
    }

    public TacheResponse creer(TacheRequest request) {
        Utilisateur utilisateur = utilisateurRepository.findById(request.utilisateurId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Utilisateur introuvable : " + request.utilisateurId()));

        Tache tache = new Tache();
        tache.setTitre(request.titre());
        tache.setDescription(request.description());
        tache.setUtilisateur(utilisateur);

        Tache sauvegardee = tacheRepository.save(tache);
        return versResponse(sauvegardee);
    }

    private TacheResponse versResponse(Tache t) {
        return new TacheResponse(
                t.getId(),
                t.getTitre(),
                t.getDescription(),
                t.getStatut(),
                t.getDateCreation(),
                t.getUtilisateur().getId());
    }

    public List<TacheResponse> lister() {
       return tacheRepository.findAll()
               .stream()
               .map(this::versResponse)
               .toList();
    }

    public TacheResponse changerStatut(Long id, StatutRequest request) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException ("Tâche introuvable : " + id));

        tache.setStatut(request.statut());

        return versResponse(tacheRepository.save(tache));
    }

    public void supprimer(Long id) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache introuvable : " + id));

        tacheRepository.delete(tache);
    }

    public TacheResponse modifier(Long id, TacheModificationRequest request) {
        Tache tache = tacheRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tache întrouvable : " + id));

        Utilisateur utilisateur = utilisateurRepository.findById(request.utilisateurId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Utilisateur introuvable : " + request.utilisateurId()));

        tache.setTitre(request.titre());
        tache.setDescription(request.description());
        tache.setUtilisateur(utilisateur);

        Tache sauvegardee = tacheRepository.save(tache);
        return versResponse(sauvegardee);
    }
}