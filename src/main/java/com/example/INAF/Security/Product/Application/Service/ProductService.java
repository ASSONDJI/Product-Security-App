package com.example.INAF.Security.Product.Application.Service;

import com.example.INAF.Security.Product.Api.Dto.ProductRequestDto;
import com.example.INAF.Security.Product.Api.Dto.ProductResponseDto;
import org.springframework.data.domain.Page;

/**
 * Service interface pour la gestion des produits.
 * Fournit les opérations CRUD avec support de pagination.
 */
public interface ProductService {

    /**
     * Crée un nouveau produit à partir d’un DTO de requête.
     *
     * @param productRequestDto Les informations du produit à créer.
     * @return Le produit créé sous forme de ProductResponseDto.
     */
    ProductResponseDto createProduct(ProductRequestDto productRequestDto);

    /**
     * Récupère une liste paginée de produits.
     *
     * @param page Le numéro de page (0-based).
     * @param size La taille de la page (nombre d’éléments).
     * @return Une page contenant les produits au format DTO.
     */
    Page<ProductResponseDto> getProduct(int page, int size);

    /**
     * Met à jour un produit existant.
     *
     * @param id                 L’identifiant du produit à mettre à jour.
     * @param productRequestDto  Les nouvelles informations du produit.
     * @return Le produit mis à jour sous forme de ProductResponseDto.
     */
    ProductResponseDto updateProduct(int id, ProductRequestDto productRequestDto);

    /**
     * Supprime un produit existant par son identifiant.
     *
     * @param id L’identifiant du produit à supprimer.
     * @return true si la suppression a réussi.
     */
    boolean deleteProduct(int id);
}
