package oi.hamadeni.productapi.dao;

import jakarta.transaction.Transactional;
import oi.hamadeni.productapi.model.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;


public interface ProduitRepository extends JpaRepository<Produit, Integer> {
    @Modifying
    @Transactional
    @Query("UPDATE Produit p set p.nom= :nom where p.code= :code")
    public void updateNom(@Param("code") int code, @Param("nom") String nom);

    @Modifying
    @Transactional
    @Query("UPDATE Produit p set p.prix= :prix where p.code= :code")
    public void updatePrix(@Param("code") int code, @Param("prix") double prix);

}
