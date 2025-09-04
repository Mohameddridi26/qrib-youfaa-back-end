package pfa.Controlleur;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
import pfa.Entity.Commande;
import pfa.Service.CommandeService;

@RestController
@RequestMapping("/api")
public class commandeController {
    @Autowired
    private CommandeService commandeService;

    // GET all commands
    @GetMapping("/commands")
    public List<Commande> getAllCommands() {
        return commandeService.getAllCommands();
    }

    // GET a specific command by ID
    @GetMapping("/commands/{id}")
    public ResponseEntity<Commande> getCommandById(@PathVariable Integer id) {
        Optional<Commande> commande = Optional.ofNullable(commandeService.getAllCommands().stream()
                .filter(c -> c.getId().equals(id)).findFirst().orElse(null));
        return commande.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST a new command
    @PostMapping("/commands")
    public Commande createCommand(@RequestBody Commande commande) {
        return commandeService.saveCommande(commande);
    }

    // PUT update a command
    @PutMapping("/commands/{id}")
    public ResponseEntity<Commande> updateCommand(@PathVariable Integer id, @RequestBody Commande commandeDetails) {
        Optional<Commande> optionalCommande = Optional.ofNullable(commandeService.getAllCommands().stream()
                .filter(c -> c.getId().equals(id)).findFirst().orElse(null));
        if (optionalCommande.isPresent()) {
            Commande commande = optionalCommande.get();
            commande.setNumeroTable(commandeDetails.getNumeroTable());
            commande.setDateCommande(commandeDetails.getDateCommande());
            commande.setStatut(commandeDetails.getStatut());
            // Save the updated commande
            Commande updatedCommande = commandeService.saveCommande(commande);
            return ResponseEntity.ok(updatedCommande);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE a command
    @DeleteMapping("/commands/{id}")
    public ResponseEntity<Void> deleteCommand(@PathVariable Integer id) {
        boolean removed = commandeService.getAllCommands().removeIf(c -> c.getId().equals(id));
        if (removed) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // Update command status
    @PutMapping("/commands/{id}/status")
    public ResponseEntity<Commande> updateCommandStatus(@PathVariable Integer id, @RequestBody String newStatus) {
        Commande updatedCommande = commandeService.updateCommandStatus(id, newStatus);
        return updatedCommande != null ? ResponseEntity.ok(updatedCommande) : ResponseEntity.notFound().build();
    }

    // Associate article with command
    @PostMapping("/commands/{commandeId}/articles/{articleId}")
    public ResponseEntity<Commande> associateArticleWithCommand(@PathVariable Integer commandeId, @PathVariable Integer articleId) {
        Commande updatedCommande = commandeService.associateArticleWithCommand(commandeId, articleId);
        return updatedCommande != null ? ResponseEntity.ok(updatedCommande) : ResponseEntity.notFound().build();
    }
}