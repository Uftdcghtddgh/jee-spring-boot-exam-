package com.bibliotheque.services;

import com.bibliotheque.entities.Emprunt;
import com.bibliotheque.entities.Livre;
import com.bibliotheque.entities.Utilisateur;
import java.util.List;

public interface IEmpruntService {
    // Ajouter un nouvel emprunt
    Emprunt ajouterEmprunt(Emprunt emprunt);

    // Consulter les livres empruntés par un utilisateur donné
    List<Livre> getLivresEmpruntesParUtilisateur(Utilisateur utilisateur);
    List<Livre> getLivresEmpruntesParUtilisateurId(Long utilisateurId);

    // Gestion des retours
    Emprunt retournerLivre(Long empruntId);

    // Récupérer tous les emprunts d'un utilisateur
    List<Emprunt> getEmpruntsParUtilisateur(Long utilisateurId);

    // CRUD complet
    List<Emprunt> getAllEmprunts();
    Emprunt getEmpruntById(Long id);
    Emprunt updateEmprunt(Long id, Emprunt emprunt);
    void deleteEmprunt(Long id);

    // Vérifier si un livre est disponible
    boolean estLivreDisponible(Long livreId);

    // Emprunts en retard
    List<Emprunt> getEmpruntsEnRetard();

    // Emprunts actifs
    List<Emprunt> getEmpruntsActifs();
}