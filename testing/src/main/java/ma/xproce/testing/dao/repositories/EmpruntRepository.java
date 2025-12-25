package com.bibliotheque.repositories;

import com.bibliotheque.entities.Emprunt;
import com.bibliotheque.entities.Livre;
import com.bibliotheque.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmpruntRepository extends JpaRepository<Emprunt, Long> {
    List<Emprunt> findByUtilisateur(Utilisateur utilisateur);
    List<Emprunt> findByLivre(Livre livre);

    @Query("SELECT e FROM Emprunt e WHERE e.dateRetourEffectif IS NULL")
    List<Emprunt> findEmpruntsActifs();

    @Query("SELECT e FROM Emprunt e WHERE e.dateRetourEffectif IS NULL AND e.dateRetourPrevu < :today")
    List<Emprunt> findEmpruntsEnRetard(LocalDate today);

    List<Emprunt> findByUtilisateurId(Long utilisateurId);

    @Query("SELECT e.livre FROM Emprunt e WHERE e.utilisateur = :utilisateur AND e.dateRetourEffectif IS NULL")
    List<Livre> findLivresEmpruntesParUtilisateur(Utilisateur utilisateur);

    @Query("SELECT e.livre FROM Emprunt e WHERE e.utilisateur.id = :utilisateurId AND e.dateRetourEffectif IS NULL")
    List<Livre> findLivresEmpruntesParUtilisateurId(Long utilisateurId);

    boolean existsByLivreAndDateRetourEffectifIsNull(Livre livre);
}