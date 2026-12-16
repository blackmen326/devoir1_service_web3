package sn.ept.edu.milia2.devoir.dto;

public class StockProduitDto {

    private Integer produitId;
    private String nomProduit;
    private Long stockRestant;


    public StockProduitDto(Integer produitId, String nomProduit, Long stockRestant) {
        this.produitId = produitId;
        this.nomProduit = nomProduit;
        this.stockRestant = stockRestant;
    }

    public Integer getProduitId() {
        return produitId;
    }

    public String getNomProduit() {
        return nomProduit;
    }

    public Long getStockRestant() {
        return stockRestant;
    }
}
