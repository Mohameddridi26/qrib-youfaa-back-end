package pfa.Service;

import pfa.Entity.Article;
import pfa.Repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArticleService {
    
    private final ArticleRepository articleRepository;
    
    @Autowired
    public ArticleService(ArticleRepository articleRepository) {
        this.articleRepository = articleRepository;
    }
    
    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }
    
    public Article getArticleById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found with id: " + id));
    }
    
    public Article createArticle(Article article) {
        return articleRepository.save(article);
    }
    
    public Article updateArticle(Long id, Article articleDetails) {
        Article article = getArticleById(id);
        article.setNom(articleDetails.getNom());
        article.setDescription(articleDetails.getDescription());
        article.setPrix(articleDetails.getPrix());
        article.setQuantiteEnStock(articleDetails.getQuantiteEnStock());
        return articleRepository.save(article);
    }
    
    public void deleteArticle(Long id) {
        Article article = getArticleById(id);
        articleRepository.delete(article);
    }
}
