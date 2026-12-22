package oi.hamadeni.productapi.controller;


import oi.hamadeni.productapi.model.Produit;
import oi.hamadeni.productapi.service.IService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class ProduitController {
    @Autowired
    private IService<Integer, Produit> service;

    @GetMapping("/produits")
    public List<Produit> All() {
        return service.All();
    }
    @PostMapping("/produits")
    public void Add(@RequestBody Produit produit) {
         service.Add(produit);
         System.out.println("operation successful");
    }
    @GetMapping("/produits/{code}")
    public Optional<Produit> Get(@PathVariable Integer code) {
        return service.get(code);
    }
    @PutMapping("/produits/{code}")
    public void Update(@RequestBody Produit produit, @PathVariable Integer code) {
        service.Update(code, produit);

    }
    @DeleteMapping("/produits/{code}")
    public void Delete(@PathVariable Integer code) {
        service.Delete(code);
    }

    @PatchMapping("/produits/{code}")
    public void Patch(@PathVariable Integer code, @RequestBody Map<String, Object> champs) {
        service.patch(code, champs);
    }
}
