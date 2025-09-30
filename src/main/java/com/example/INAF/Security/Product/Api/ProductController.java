package com.example.INAF.Security.Product.Api;

import com.example.INAF.Security.Product.Api.Dto.ProductRequestDto;
import com.example.INAF.Security.Product.Api.Dto.ProductResponseDto;
import com.example.INAF.Security.Product.Application.Service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Contrôleur REST pour la gestion des produits.
 * Fournit des endpoints pour créer, lire, mettre à jour et supprimer des produits.
 */
@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @Operation(summary = "Créer un nouveau produit", description = "Crée un produit et retourne le produit créé.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produit créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Requête invalide")
    })
    @PostMapping
    public ResponseEntity<ProductResponseDto> create(
            @Parameter(description = "Objet contenant les informations du produit à créer")
            @RequestBody ProductRequestDto dto) {
        return ResponseEntity.ok(productService.createProduct(dto));
    }

    @Operation(summary = "Récupérer tous les produits", description = "Retourne une liste paginée de tous les produits.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Liste de produits récupérée avec succès")
    })
    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> getAll(
            @Parameter(description = "Numéro de la page (défaut 0)")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Taille de la page (défaut 10)")
            @RequestParam(defaultValue = "10") int size
    ) {
        return ResponseEntity.ok(productService.getProduct(page, size));
    }

    @Operation(summary = "Mettre à jour un produit existant", description = "Met à jour les informations d'un produit existant.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produit mis à jour avec succès"),
            @ApiResponse(responseCode = "404", description = "Produit non trouvé")
    })
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponseDto> update(
            @Parameter(description = "Identifiant du produit à mettre à jour")
            @PathVariable int id,
            @Parameter(description = "Nouvelle information du produit")
            @RequestBody ProductRequestDto dto
    ) {
        return ResponseEntity.ok(productService.updateProduct(id, dto));
    }

    @Operation(summary = "Supprimer un produit", description = "Supprime un produit existant par son identifiant.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produit supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Produit non trouvé")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(
            @Parameter(description = "Identifiant du produit à supprimer")
            @PathVariable int id
    ) {
        productService.deleteProduct(id);
        return ResponseEntity.ok("Produit supprimé avec succès !");
    }
}
