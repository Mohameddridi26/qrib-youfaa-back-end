package pfa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pfa.Entity.ArticleCommande;

public interface ArticleCommandeRepository extends JpaRepository<ArticleCommande, Integer> {
}