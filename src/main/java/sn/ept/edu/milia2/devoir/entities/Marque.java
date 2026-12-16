package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "marque")
public class Marque {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "NOM", nullable = false)
    private String nom;

    @OneToMany(mappedBy = "marque")
    private Set<Produit> produits = new LinkedHashSet<>();


}