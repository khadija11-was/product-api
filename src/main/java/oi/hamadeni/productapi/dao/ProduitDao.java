package oi.hamadeni.productapi.dao;


import oi.hamadeni.productapi.model.Produit;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class ProduitDao implements IDao<Integer, Produit> {
    private final ProduitRepository repository;
    public ProduitDao(ProduitRepository repository) {
        this.repository = repository;
    }


    @Override
    public void Add(Produit obj) {
        repository.save(obj);
    }

    @Override
    public Optional<Produit> get(Integer code) {

        return repository.findById(code);
    }

    @Override
    public void Update(Integer code, Produit obj) {

        if(repository.existsById(code)) {
            repository.save(obj);
        }
    }

    @Override
    public void Delete(Integer code) {

        repository.deleteById(code);
    }

    @Override
    public List<Produit> All() {

        return repository.findAll();
    }

    @Override
    public void patch(Integer code, Map<String, Object> champs) {
        if(!repository.existsById(code)) return;
        if(champs.get("prix") instanceof Number a) {
            repository.updatePrix(code, a.doubleValue());
        }
        if(champs.get("nom") instanceof String nom) {
            repository.updateNom(code, nom);
        }
    }

}
