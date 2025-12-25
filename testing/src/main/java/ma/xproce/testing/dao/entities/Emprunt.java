package com.bibliotheque.entities;

import javax.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "emprunt")
public class Emprunt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "date_emprunt", nullable = false)
    private LocalDate dateEmprunt;

    @Column(name = "date_retour_prevu", nullable = false)
    private LocalDate dateRetourPrevu;

    @Column(name = "date_retour_effectif")
    private LocalDate dateRetourEffectif;

    @ManyToOne
    @JoinColumn(name = "utilisateur_id", nullable = false)
    private Utilisateur utilisateur;

    @ManyToOne
    @JoinColumn(name = "livre_id", nullable = false)
    private Livre livre;

    // Constructeur par défaut
    public Emprunt() {
        this.dateEmprunt = LocalDate.now();
    }

    // Getters et Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDateEmprunt() { return dateEmprunt; }
    public void setDateEmprunt(LocalDate dateEmprunt) {
        this.dateEmprunt = dateEmprunt;
    }

    public LocalDate getDateRetourPrevu() { return dateRetourPrevu; }
    public void setDateRetourPrevu(LocalDate dateRetourPrevu) {
        this.dateRetourPrevu = dateRetourPrevu;
    }

    public LocalDate getDateRetourEffectif() { return dateRetourEffectif; }
    public void setDateRetourEffectif(LocalDate dateRetourEffectif) {
        this.dateRetourEffectif = dateRetourEffectif;
    }

    public Utilisateur getUtilisateur() { return utilisateur; }
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    public Livre getLivre() { return livre; }
    public void setLivre(Livre livre) {
        this.livre = livre;
    }

    // Méthodes métier
    public boolean estEnRetard() {
        if (dateRetourEffectif != null) {
            return dateRetourEffectif.isAfter(dateRetourPrevu);
        }
        return LocalDate.now().isAfter(dateRetourPrevu);
    }

    public boolean estRetourne() {
        return dateRetourEffectif != null;
    }
}