package com.bibliotheque.controllers;

import com.bibliotheque.entities.Emprunt;
import com.bibliotheque.entities.Livre;
import com.bibliotheque.entities.Utilisateur;
import com.bibliotheque.services.IEmpruntService;
import com.bibliotheque.services.ILivreService;
import com.bibliotheque.services.IUtilisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/emprunts")
public class EmpruntController {

    @Autowired
    private IEmpruntService empruntService;

    @Autowired
    private ILivreService livreService;

    @Autowired
    private IUtilisateurService utilisateurService;

    // 3.a) Enregistrer un emprunt (Formulaire)
    @GetMapping("/nouveau")
    public String showEmpruntForm(Model model) {
        model.addAttribute("emprunt", new Emprunt());

        // Liste des livres disponibles
        List<Livre> livresDisponibles = livreService.getLivresDisponibles();
        model.addAttribute("livres", livresDisponibles);

        // Liste des utilisateurs
        List<Utilisateur> utilisateurs = utilisateurService.getAllUtilisateurs();
        model.addAttribute("utilisateurs", utilisateurs);

        return "emprunts/form";
    }

    // 3.a) Enregistrer un emprunt (POST)
    @PostMapping
    public String enregistrerEmprunt(@ModelAttribute Emprunt emprunt,
                                     @RequestParam Long utilisateurId,
                                     @RequestParam Long livreId) {
        // Récupérer l'utilisateur et le livre
        Utilisateur utilisateur = utilisateurService.getUtilisateurById(utilisateurId);
        Livre livre = livreService.getLivreById(livreId);

        emprunt.setUtilisateur(utilisateur);
        emprunt.setLivre(livre);

        empruntService.ajouterEmprunt(emprunt);
        return "redirect:/emprunts";
    }

    // 3.b) Consulter la liste des emprunts pour un utilisateur donné
    @GetMapping("/utilisateur/{utilisateurId}")
    public String getEmpruntsParUtilisateur(@PathVariable Long utilisateurId, Model model) {
        // Récupérer les emprunts
        List<Emprunt> emprunts = empruntService.getEmpruntsParUtilisateur(utilisateurId);
        model.addAttribute("emprunts", emprunts);

        // Récupérer l'utilisateur
        Utilisateur utilisateur = utilisateurService.getUtilisateurById(utilisateurId);
        model.addAttribute("utilisateur", utilisateur);

        return "emprunts/liste-utilisateur";
    }

    // Liste complète des emprunts
    @GetMapping
    public String listEmprunts(Model model) {
        List<Emprunt> emprunts = empruntService.getAllEmprunts();
        model.addAttribute("emprunts", emprunts);
        return "emprunts/liste";
    }

    // Détails d'un emprunt
    @GetMapping("/{id}")
    public String viewEmprunt(@PathVariable Long id, Model model) {
        Emprunt emprunt = empruntService.getEmpruntById(id);
        model.addAttribute("emprunt", emprunt);
        return "emprunts/details";
    }

    // Retourner un livre
    @GetMapping("/{id}/retourner")
    public String retournerLivre(@PathVariable Long id) {
        empruntService.retournerLivre(id);
        return "redirect:/emprunts";
    }

    // Formulaire de recherche par date
    @GetMapping("/recherche")
    public String rechercheEmprunts(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateDebut,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate dateFin,
            Model model) {

        if (dateDebut != null && dateFin != null) {
            // Implémenter la recherche par période
            List<Emprunt> emprunts = empruntService.getAllEmprunts(); // À filtrer selon les dates
            model.addAttribute("emprunts", emprunts);
        }

        model.addAttribute("dateDebut", dateDebut);
        model.addAttribute("dateFin", dateFin);
        return "emprunts/recherche";
    }

    // Emprunts en retard
    @GetMapping("/retard")
    public String listEmpruntsEnRetard(Model model) {
        List<Emprunt> empruntsEnRetard = empruntService.getEmpruntsEnRetard();
        model.addAttribute("emprunts", empruntsEnRetard);
        return "emprunts/retard";
    }
}