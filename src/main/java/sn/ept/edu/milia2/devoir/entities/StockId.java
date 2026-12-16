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
public class StockId implements Serializable {
    @Serial
    private static final long serialVersionUID = -6139143194967402216L;
    @Column(name = "MAGASIN_ID", nullable = false)
    private Integer magasinId;

    @Column(name = "PRODUIT_ID", nullable = false)
    private Integer produitId;


}