package com.ehei.gi4.service;

import com.ehei.gi4.model.Produit;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class ProduitServiceTest {

    @Test
    public void testAjoutProduit() {
        ProduitService service = new ProduitService();
        Produit p = new Produit(1L, "Laptop", 1200, 5);

        service.ajouterProduit(p);

        Assertions.assertEquals(1, service.getProduits().size());
    }

    @Test
    public void testAjoutProduitDuplique() {
        ProduitService service = new ProduitService();
        Produit p = new Produit(1L, "Laptop", 1200, 5);

        service.ajouterProduit(p);

        Assertions.assertThrows(RuntimeException.class, () -> {
            service.ajouterProduit(new Produit(1L, "Laptop", 1500, 3));
        });
    }

    @Test
    public void testMiseAJour() {
        ProduitService service = new ProduitService();
        Produit p = new Produit(1L, "Phone", 800, 10);
        service.ajouterProduit(p);

        service.mettreAJourProduit(1L, new Produit(1L, "Phone Max", 1000, 8));

        Assertions.assertEquals("Phone Max", service.trouverParId(1L).getNom());
    }

    @Test
    public void testSuppression() {
        ProduitService service = new ProduitService();
        Produit p = new Produit(1L, "Tablet", 500, 2);
        service.ajouterProduit(p);

        service.supprimerProduit(1L);

        Assertions.assertEquals(0, service.getProduits().size());
    }
}
