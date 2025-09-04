package pfa.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import pfa.Repository.CommandeRepository;
import pfa.Repository.ArticleCommandeRepository;
import pfa.Entity.Commande;
import pfa.Entity.ArticleCommande;

@Service
public class CommandeService {
    @Autowired
    private CommandeRepository commandeRepository;
    @Autowired
    private ArticleCommandeRepository articleCommandeRepository;

    public Commande updateCommandStatus(Integer id, String newStatus) {
        Optional<Commande> optionalCommande = commandeRepository.findById(id);
        if (optionalCommande.isPresent()) {
            Commande commande = optionalCommande.get();
            commande.setStatut(newStatus);
            return commandeRepository.save(commande);
        }
        return null;
    }

    public Commande associateArticleWithCommand(Integer commandeId, Integer articleId) {
        Optional<Commande> optionalCommande = commandeRepository.findById(commandeId);
        Optional<ArticleCommande> optionalArticle = articleCommandeRepository.findById(articleId);
        if (optionalCommande.isPresent() && optionalArticle.isPresent()) {
            Commande commande = optionalCommande.get();
            ArticleCommande article = optionalArticle.get();
            article.setCommande(commande);
            commande.getArticles().add(article);
            commandeRepository.save(commande);
            return commande;
        }
        return null;
    }

    public List<Commande> getAllCommands() {
        return commandeRepository.findAll();
    }

    public Commande saveCommande(Commande commande) {
        return commandeRepository.save(commande);
    }
}