package pfa.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class InstructionSpeciale {
    @Id
    private Integer id;
    private String texte;
    private Integer articleCommandeId;

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getTexte() { return texte; }
    public void setTexte(String texte) { this.texte = texte; }
    public Integer getArticleCommandeId() { return articleCommandeId; }
    public void setArticleCommandeId(Integer articleCommandeId) { this.articleCommandeId = articleCommandeId; }
}