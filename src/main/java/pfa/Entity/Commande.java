package pfa.Entity;

import jakarta.persistence.*;
import java.util.Date;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "commandes")
public class Commande {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(name = "numero_table")
    private Integer numeroTable;
    
    @Column(name = "date_commande")
    @Temporal(TemporalType.TIMESTAMP)
    private Date dateCommande = new Date();
    
    private String statut;

    @OneToMany(mappedBy = "commande", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ArticleCommande> articles = new ArrayList<>();

    // Helper method to add article
    public void addArticle(ArticleCommande article) {
        articles.add(article);
        article.setCommande(this);
    }

    // Helper method to remove article
    public void removeArticle(ArticleCommande article) {
        articles.remove(article);
        article.setCommande(null);
    }

    // Getters and Setters
    public Integer getId() { return id; }
    
    public void setId(Integer id) { this.id = id; }
    
    public Integer getNumeroTable() { return numeroTable; }
    
    public void setNumeroTable(Integer numeroTable) { 
        this.numeroTable = numeroTable; 
    }
    
    public Date getDateCommande() { 
        return dateCommande; 
    }
    
    public void setDateCommande(Date dateCommande) { 
        this.dateCommande = dateCommande; 
    }
    
    public String getStatut() { 
        return statut; 
    }
    
    public void setStatut(String statut) { 
        this.statut = statut; 
    }
    
    public List<ArticleCommande> getArticles() { 
        return articles; 
    }
    
    public void setArticles(List<ArticleCommande> articles) { 
        this.articles = articles; 
    }
}