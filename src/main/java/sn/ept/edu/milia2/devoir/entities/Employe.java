package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "employe")
public class Employe {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "PRENOM", nullable = false, length = 50)
    private String prenom;

    @Column(name = "NOM", nullable = false, length = 50)
    private String nom;

    @Column(name = "EMAIL", nullable = false)
    private String email;

    @Column(name = "TELEPHONE", length = 25)
    private String telephone;

    @Column(name = "ACTIF", nullable = false)
    private Byte actif;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @ManyToOne(fetch = FetchType.LAZY)
    @OnDelete(action = OnDeleteAction.SET_NULL)
    @JoinColumn(name = "MANAGER_ID")
    private Employe manager;

    @OneToMany(mappedBy = "vendeur")
    private Set<Commande> commandes = new LinkedHashSet<>();

    @OneToMany(mappedBy = "manager")
    private Set<Employe> employes = new LinkedHashSet<>();


}