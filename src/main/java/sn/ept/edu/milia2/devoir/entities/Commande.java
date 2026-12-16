package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDate;
import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "commande")
public class Commande {
    @Id
    @Column(name = "NUMERO", nullable = false)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @Column(name = "STATUT", nullable = false)
    private Byte statut;

    @Column(name = "DATE_COMMANDE", nullable = false)
    private LocalDate dateCommande;

    @Column(name = "DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "VENDEUR_ID", nullable = false)
    private Employe vendeur;

    @OneToMany(mappedBy = "numeroCommande")
    private Set<ArticleCommande> articleCommandes = new LinkedHashSet<>();


}