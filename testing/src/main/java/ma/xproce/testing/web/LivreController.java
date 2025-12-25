package ma.xproce.testing.web;

package com.bibliotheque.controllers;

import com.bibliotheque.entities.Livre;
import com.bibliotheque.services.ILivreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/livres")
public class LivreController {

    @Autowired
    private ILivreService livreService;

    @GetMapping
    public String listLivres(Model model) {
        List<Livre> livres = livreService.getAllLivres();
        model.addAttribute("livres", livres);
        return "livres/liste";
    }

    @GetMapping("/nouveau")
    public String showAddForm(Model model) {
        model.addAttribute("livre", new Livre());
        return "livres/form";
    }

    @PostMapping
    public String addLivre(@ModelAttribute Livre livre) {
        livreService.ajouterLivre(livre);
        return "redirect:/livres";
    }

    @GetMapping("/{id}")
    public String viewLivre(@PathVariable Long id, Model model) {
        Livre livre = livreService.getLivreById(id);
        model.addAttribute("livre", livre);
        return "livres/details";
    }

    @GetMapping("/{id}/modifier")
    public String showEditForm(@PathVariable Long id, Model model) {
        Livre livre = livreService.getLivreById(id);
        model.addAttribute("livre", livre);
        return "livres/form";
    }

    @PostMapping("/{id}")
    public String updateLivre(@PathVariable Long id, @ModelAttribute Livre livre) {
        livreService.updateLivre(id, livre);
        return "redirect:/livres";
    }

    @GetMapping("/{id}/supprimer")
    public String deleteLivre(@PathVariable Long id) {
        livreService.deleteLivre(id);
        return "redirect:/livres";
    }

    @GetMapping("/disponibles")
    public String listLivresDisponibles(Model model) {
        List<Livre> livres = livreService.getLivresDisponibles();
        model.addAttribute("livres", livres);
        return "livres/disponibles";
    }
}
