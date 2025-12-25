package com.bibliotheque.repositories;

import com.bibliotheque.entities.Livre;
import com.bibliotheque.entities.StatusLivre;
import com.bibliotheque.entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LivreRepository extends JpaRepository<Livre, Long> {
    List<Livre> findByTitreContainingIgnoreCase(String titre);
    List<Livre> findByAuteurContainingIgnoreCase(String auteur);
    List<Livre> findByIsbn(String isbn);
    List<Livre> findByStatus(StatusLivre status);
    List<Livre> findByProprietaire(Utilisateur proprietaire);

    @Query("SELECT l FROM Livre l WHERE l.status = 'DISPONIBLE'")
    List<Livre> findLivresDisponibles();

    @Query("SELECT l FROM Livre l WHERE l.status = 'EMPRUNTE'")
    List<Livre> findLivresEmpruntes();
}