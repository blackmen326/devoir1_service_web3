package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "article_commande")
public class ArticleCommande {
    @EmbeddedId
    private ArticleCommandeId id;

    @MapsId("numeroCommande")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "NUMERO_COMMANDE", nullable = false)
    private Commande numeroCommande;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "PRODUIT_ID", nullable = false, referencedColumnName = "ID")
    private Produit produit;

    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @ColumnDefault("0.00")
    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise;


}