package pfa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pfa.Entity.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Integer> {
}