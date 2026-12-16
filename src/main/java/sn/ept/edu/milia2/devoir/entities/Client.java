package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.LinkedHashSet;
import java.util.Set;

@Getter
@Setter
@Entity
@Table(name = "client")
public class Client extends Personne {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Column(name = "ADRESSE")
    private String adresse;

    @Column(name = "VILLE", length = 50)
    private String ville;

    @Column(name = "ETAT", length = 25)
    private String etat;

    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;

    @OneToMany(mappedBy = "client")
    private Set<Commande> commandes = new LinkedHashSet<>();


}