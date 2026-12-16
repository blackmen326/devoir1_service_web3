package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

@Getter
@Setter
@Entity
@Table(name = "stock")
public class Stock {
    @EmbeddedId
    private StockId id;

    @MapsId("magasinId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "MAGASIN_ID", nullable = false, referencedColumnName = "ID")
    private Magasin magasin;

    @MapsId("produitId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @ColumnDefault("0")
    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;


}