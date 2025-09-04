package pfa.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pfa.Entity.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}