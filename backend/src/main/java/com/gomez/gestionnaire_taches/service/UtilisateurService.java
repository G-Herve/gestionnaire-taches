package com.gomez.gestionnaire_taches.service;

import com.gomez.gestionnaire_taches.dto.UtilisateurRequest;
import com.gomez.gestionnaire_taches.dto.UtilisateurResponse;
import com.gomez.gestionnaire_taches.exception.ConflictException;
import com.gomez.gestionnaire_taches.model.Utilisateur;
import com.gomez.gestionnaire_taches.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public UtilisateurService(UtilisateurRepository utilisateurRepository,
                              PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UtilisateurResponse creer(UtilisateurRequest request) {
        if (utilisateurRepository.existsByEmail(request.email())) {
            throw new ConflictException("Email déjà utilisé : " + request.email());
        }

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(request.nom());
        utilisateur.setEmail(request.email());
        utilisateur.setMotDePasse(passwordEncoder.encode(request.motDePasse()));

        Utilisateur sauvegarde = utilisateurRepository.save(utilisateur);
        return versResponse(sauvegarde);
    }

    private UtilisateurResponse versResponse(Utilisateur u) {
        return new UtilisateurResponse(u.getId(), u.getNom(), u.getEmail());
    }
}
