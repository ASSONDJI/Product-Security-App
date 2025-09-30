package com.example.INAF.Security.Product.Infrastructure;

import com.example.INAF.Security.Product.Domain.ProductModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository pour l'accès aux données de produits.
 * Fournit des méthodes CRUD via {@link JpaRepository}.
 */
@Repository
public interface ProductRepository extends JpaRepository<ProductModel, Integer> {
    // Tu peux ajouter des méthodes de recherche personnalisées ici si nécessaire.
    // Exemple : Optional<ProductModel> findByName(String name);
}
