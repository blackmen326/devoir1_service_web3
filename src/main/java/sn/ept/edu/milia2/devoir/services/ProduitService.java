package sn.ept.edu.milia2.devoir.services;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.ept.edu.milia2.devoir.entities.Produit;
import sn.ept.edu.milia2.devoir.repository.ProduitRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProduitService {
    private final ProduitRepository produitRepository;
    
    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }
}
