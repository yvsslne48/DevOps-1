package com.ehei.gi4.service;

import com.ehei.gi4.model.Produit;
import java.util.ArrayList;
import java.util.List;

public class ProduitService {

    private List<Produit> produits = new ArrayList<>();

    public void ajouterProduit(Produit produit) {
        validerProduit(produit);

        if (trouverParId(produit.getId()) != null 
         || trouverParNom(produit.getNom()) != null) {
            throw new RuntimeException("Produit déjà existant !");
        }

        produits.add(produit);
    }

    public Produit trouverParId(Long id) {
        return produits.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst().orElse(null);
    }

    public Produit trouverParNom(String nom) {
        return produits.stream()
                .filter(p -> p.getNom().equalsIgnoreCase(nom))
                .findFirst().orElse(null);
    }

    public void mettreAJourProduit(Long id, Produit nouveau) {
        validerProduit(nouveau);

        Produit existant = trouverParId(id);
        if (existant == null) {
            throw new RuntimeException("Produit inexistant !");
        }

        existant.setNom(nouveau.getNom());
        existant.setPrix(nouveau.getPrix());
        existant.setQuantite(nouveau.getQuantite());
    }

    public void supprimerProduit(Long id) {
        Produit existant = trouverParId(id);
        if (existant == null) {
            throw new RuntimeException("Produit introuvable !");
        }

        produits.remove(existant);
    }

    public List<Produit> getProduits() {
        return produits;
    }

    private void validerProduit(Produit produit) {
        if (produit.getPrix() <= 0 || produit.getQuantite() < 0) {
            throw new RuntimeException("Données invalides !");
        }
    }
}
