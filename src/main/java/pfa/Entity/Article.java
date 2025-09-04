package pfa.Entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "articlecommande")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    
    @Column(name = "nom")
    private String nom;
    
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "prix")
    private Double prix;
    
    @Column(name = "quantite_en_stock")
    private Integer quantiteEnStock;
    
    @Column(name = "nom_produit")
    private String nomProduit;
    
    @Column(name = "type")
    private String type;
    
    @Column(name = "quantite")
    private Integer quantite;
    
    @Column(name = "commande_id")
    private Long commandeId;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    // Remove any getters/setters that might be causing conflicts
    // Let Lombok handle the generation
    
    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (updatedAt == null) {
            updatedAt = LocalDateTime.now();
        }
        if (quantiteEnStock == null) {
            quantiteEnStock = 0;
        }
        if (quantite == null) {
            quantite = 0;
        }
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}
