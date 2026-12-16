package sn.ept.edu.milia2.devoir.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class ArticleCommandeId implements Serializable {
    @Serial
    private static final long serialVersionUID = 4199602849106400467L;
    @Column(name = "NUMERO_COMMANDE", nullable = false)
    private Integer numeroCommande;

    @Column(name = "LIGNE", nullable = false)
    private Integer ligne;


}