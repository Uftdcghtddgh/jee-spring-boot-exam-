package com.bibliotheque.services.impl;

import com.bibliotheque.entities.Emprunt;
import com.bibliotheque.entities.Livre;
import com.bibliotheque.entities.StatusLivre;
import com.bibliotheque.entities.Utilisateur;
import com.bibliotheque.repositories.EmpruntRepository;
import com.bibliotheque.repositories.LivreRepository;
import com.bibliotheque.repositories.UtilisateurRepository;
import com.bibliotheque.services.IEmpruntService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class EmpruntServiceImpl implements IEmpruntService {

    @Autowired
    private EmpruntRepository empruntRepository;

    @Autowired
    private LivreRepository livreRepository;

    @Autowired
    private UtilisateurRepository utilisateurRepository;

    @Override
    public Emprunt ajouterEmprunt(Emprunt emprunt) {
        // Vérifier si le livre est disponible
        Livre livre = emprunt.getLivre();
        if (livre.getStatus() != StatusLivre.DISPONIBLE) {
            throw new IllegalStateException("Le livre n'est pas disponible pour l'emprunt");
        }

        // Vérifier si l'utilisateur existe
        if (emprunt.getUtilisateur().getId() == null) {
            throw new IllegalArgumentException("L'utilisateur doit être enregistré");
        }

        // Mettre à jour le statut du livre
        livre.setStatus(StatusLivre.EMPRUNTE);
        livreRepository.save(livre);

        // Définir la date d'emprunt si non définie
        if (emprunt.getDateEmprunt() == null) {
            emprunt.setDateEmprunt(LocalDate.now());
        }

        // Définir la date de retour prévue (par défaut 15 jours)
        if (emprunt.getDateRetourPrevu() == null) {
            emprunt.setDateRetourPrevu(emprunt.getDateEmprunt().plusDays(15));
        }

        return empruntRepository.save(emprunt);
    }

    @Override
    public List<Livre> getLivresEmpruntesParUtilisateur(Utilisateur utilisateur) {
        return empruntRepository.findLivresEmpruntesParUtilisateur(utilisateur);
    }

    @Override
    public List<Livre> getLivresEmpruntesParUtilisateurId(Long utilisateurId) {
        return empruntRepository.findLivresEmpruntesParUtilisateurId(utilisateurId);
    }

    @Override
    public Emprunt retournerLivre(Long empruntId) {
        Optional<Emprunt> optionalEmprunt = empruntRepository.findById(empruntId);
        if (optionalEmprunt.isPresent()) {
            Emprunt emprunt = optionalEmprunt.get();
            emprunt.setDateRetourEffectif(LocalDate.now());

            // Mettre à jour le statut du livre
            Livre livre = emprunt.getLivre();
            livre.setStatus(StatusLivre.DISPONIBLE);
            livreRepository.save(livre);

            return empruntRepository.save(emprunt);
        }
        throw new RuntimeException("Emprunt non trouvé avec l'ID: " + empruntId);
    }

    @Override
    public List<Emprunt> getEmpruntsParUtilisateur(Long utilisateurId) {
        return empruntRepository.findByUtilisateurId(utilisateurId);
    }

    @Override
    public List<Emprunt> getAllEmprunts() {
        return empruntRepository.findAll();
    }

    @Override
    public Emprunt getEmpruntById(Long id) {
        return empruntRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Emprunt non trouvé avec l'ID: " + id));
    }

    @Override
    public Emprunt updateEmprunt(Long id, Emprunt empruntDetails) {
        Emprunt emprunt = getEmpruntById(id);
        emprunt.setDateEmprunt(empruntDetails.getDateEmprunt());
        emprunt.setDateRetourPrevu(empruntDetails.getDateRetourPrevu());
        emprunt.setDateRetourEffectif(empruntDetails.getDateRetourEffectif());
        emprunt.setUtilisateur(empruntDetails.getUtilisateur());
        emprunt.setLivre(empruntDetails.getLivre());
        return empruntRepository.save(emprunt);
    }

    @Override
    public void deleteEmprunt(Long id) {
        Emprunt emprunt = getEmpruntById(id);
        // Si l'emprunt est actif, rendre le livre disponible
        if (!emprunt.estRetourne()) {
            Livre livre = emprunt.getLivre();
            livre.setStatus(StatusLivre.DISPONIBLE);
            livreRepository.save(livre);
        }
        empruntRepository.delete(emprunt);
    }

    @Override
    public boolean estLivreDisponible(Long livreId) {
        Optional<Livre> livre = livreRepository.findById(livreId);
        return livre.isPresent() && livre.get().getStatus() == StatusLivre.DISPONIBLE;
    }

    @Override
    public List<Emprunt> getEmpruntsEnRetard() {
        return empruntRepository.findEmpruntsEnRetard(LocalDate.now());
    }

    @Override
    public List<Emprunt> getEmpruntsActifs() {
        return empruntRepository.findEmpruntsActifs();
    }
}