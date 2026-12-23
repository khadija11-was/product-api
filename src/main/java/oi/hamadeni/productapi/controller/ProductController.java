package oi.hamadeni.productapi.controller;

import oi.hamadeni.productapi.model.Produit;
import oi.hamadeni.productapi.service.IService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Contrôleur pour Thymeleaf
 * Il complète ProduitController (API REST sous /api) sans le modifier.
 */
@Controller
public class ProductController {
    private final IService<Integer, Produit> service;
    public ProductController(IService<Integer, Produit> service) {
        this.service = service;
    }

    @GetMapping("/")
    public String accueil() {
        return "redirect:/produits";
    }

    // ---------- Liste ----------
    @GetMapping("/produits")
    public String liste(Model model) {
        model.addAttribute("produits", service.All());
        return "produits/liste";
    }

    // ---------- Ajout ----------
    @GetMapping("/produits/nouveau")
    public String formAjout(Model model) {
        model.addAttribute("produit", new Produit());
        model.addAttribute("modeEdition", false);
        return "produits/form";
    }

    @PostMapping("/produits")
    public String ajouter(@ModelAttribute("produit") Produit produit,
                          BindingResult result,
                          Model model,
                          RedirectAttributes ra) {
        valider(produit, result);
        if (produit.getCode() != null && service.get(produit.getCode()).isPresent()) {
            result.rejectValue("code", "duplicate", "Ce code existe déjà.");
        }
        if (result.hasErrors()) {
            model.addAttribute("modeEdition", false);
            return "produits/form";
        }
        service.Add(produit);
        ra.addFlashAttribute("message", "Produit « " + produit.getNom() + " » ajouté.");
        return "redirect:/produits";
    }

    // ---------- Modification ----------
    //@PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/produits/{code}/modifier")
    public String formModification(@PathVariable Integer code,
                                   Model model,
                                   RedirectAttributes ra) {
        return service.get(code)
                .map(p -> {
                    model.addAttribute("produit", p);
                    model.addAttribute("modeEdition", true);
                    return "produits/form";
                })
                .orElseGet(() -> {
                    ra.addFlashAttribute("erreur", "Produit introuvable (code " + code + ").");
                    return "redirect:/produits";
                });
    }

    @PostMapping("/produits/{code}/modifier")
    public String modifier(@PathVariable Integer code,
                           @ModelAttribute("produit") Produit produit,
                           BindingResult result,
                           Model model,
                           RedirectAttributes ra) {
        produit.setCode(code); // le code de l'URL fait foi
        valider(produit, result);
        if (result.hasErrors()) {
            model.addAttribute("modeEdition", true);
            return "produits/form";
        }
        service.Update(code, produit);
        ra.addFlashAttribute("message", "Produit « " + produit.getNom() + " » modifié.");
        return "redirect:/produits";
    }

    // ---------- Suppression ----------
    @PostMapping("/produits/{code}/supprimer")
    public String supprimer(@PathVariable Integer code, RedirectAttributes ra) {
        if (service.get(code).isPresent()) {
            service.Delete(code);
            ra.addFlashAttribute("message", "Produit supprimé.");
        } else {
            ra.addFlashAttribute("erreur", "Produit introuvable (code " + code + ").");
        }
        return "redirect:/produits";
    }

    // ---------- Validation simple ----------
    private void valider(Produit p, BindingResult result) {
        if (p.getCode() == null && !result.hasFieldErrors("code")) {
            result.rejectValue("code", "required", "Le code est obligatoire.");
        }
        if (p.getNom() == null || p.getNom().isBlank()) {
            result.rejectValue("nom", "required", "Le nom est obligatoire.");
        }
        if (!result.hasFieldErrors("prix") && p.getPrix() < 0) {
            result.rejectValue("prix", "negative", "Le prix ne peut pas être négatif.");
        }
    }
}