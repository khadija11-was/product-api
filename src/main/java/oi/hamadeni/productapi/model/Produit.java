package oi.hamadeni.productapi.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "produit")
public class Produit {
    @Id
    private Integer code;
    private String nom;
    private double prix;
    public Produit() { }
    public Produit(Integer code, String nom, double prix) {
        this.code = code;
        this.nom = nom;
        this.prix = prix;
    }
    public Produit(Integer code) {
        this. code = code;
    }
    public Integer getCode() { return code; }
    public void setCode(Integer code) { this.code = code; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public double getPrix() { return prix; }
    public void setPrix(double prix) { this.prix = prix; }
}
