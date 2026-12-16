package sn.ept.edu.milia2.devoir.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ept.edu.milia2.devoir.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}
