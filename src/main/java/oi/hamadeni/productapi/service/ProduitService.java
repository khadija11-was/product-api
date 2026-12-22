package oi.hamadeni.productapi.service;

import oi.hamadeni.productapi.dao.IDao;
import oi.hamadeni.productapi.model.Produit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ProduitService implements IService<Integer, Produit>{

    private final IDao<Integer, Produit> dao;
    public ProduitService(IDao<Integer, Produit> dao) {
        this.dao = dao;
    }
    public void Add(Produit obj) {
        dao.Add(obj);

    }

    @Override
    public Optional<Produit> get(Integer code) {
        return dao.get(code);
    }

    @Override
    public void Update(Integer code, Produit obj) {
        dao.Update(code, obj);

    }

    @Override
    public void Delete(Integer code) {
        dao.Delete(code);

    }

    @Override
    public List<Produit> All() {
        return dao.All();
    }

    @Override
    public void patch(Integer code, Map<String, Object> champs) {
        dao.patch(code, champs);
    }
}
