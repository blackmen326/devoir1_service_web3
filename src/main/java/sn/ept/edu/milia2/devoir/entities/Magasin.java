package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "magasin",catalog = "vente")
public class Magasin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @Column(name = "TELEPHONE", length = 25)
    private String telephone;

    @Column(name = "EMAIL")
    private String email;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "VILLE")
    private String ville;

    @Column(name = "ETAT", length = 25)
    private String etat;

    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;

    @OneToMany
    @JoinColumn(name = "MAGASIN_ID")
    private Set<Commande> commandes = new LinkedHashSet<>();

    @OneToMany
    @JoinColumn(name = "MAGASIN_ID")
    private Set<Employe> employes = new LinkedHashSet<>();


}