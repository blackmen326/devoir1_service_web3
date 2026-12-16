package sn.ept.edu.milia2.devoir.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.ept.edu.milia2.devoir.dto.StockProduitDto;
import sn.ept.edu.milia2.devoir.entities.Produit;

import java.util.List;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
    @Query("""
        SELECT new sn.ept.edu.milia2.devoir.dto.StockProduitDto(
            p.id,
            p.nom,
            COALESCE(SUM(s.quantite), 0)
        )
        FROM Produit p
        LEFT JOIN p.stocks s
        GROUP BY p.id, p.nom
        ORDER BY p.id
    """)
    List<StockProduitDto> findStockRestantParProduit();
}
