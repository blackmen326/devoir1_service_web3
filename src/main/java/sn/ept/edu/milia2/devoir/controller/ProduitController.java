package sn.ept.edu.milia2.devoir.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sn.ept.edu.milia2.devoir.entities.Produit;
import sn.ept.edu.milia2.devoir.services.ProduitService;

import sn.ept.edu.milia2.devoir.dto.StockProduitDto;

import java.util.List;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {

    private final ProduitService produitService;

    public ProduitController(ProduitService produitService) {
        this.produitService = produitService;
    }

    @GetMapping
    public List<Produit> getAllProduits() {
        return produitService.getAllProduits();
    }

    @GetMapping("/stock")
    public List<StockProduitDto> getStockRestantParProduit() {
        return produitService.getStockRestantParProduit();
    }
}