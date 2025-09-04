package pfa.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Produit {
    @Id
    private Integer id;
    private String nom;
    private String type;
    private Double prix;
    private Integer disponible;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public Double getPrix() { return prix; }
    public void setPrix(Double prix) { this.prix = prix; }
    public Integer getDisponible() { return disponible; }
    public void setDisponible(Integer disponible) { this.disponible = disponible; }
}