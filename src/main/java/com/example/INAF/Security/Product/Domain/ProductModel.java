package com.example.INAF.Security.Product.Domain;

import jakarta.persistence.*;
import lombok.*;

/**
 * Entité représentant un produit dans le système.
 * Mappée sur la base de données via JPA/Hibernate.
 */
@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductModel {

    /**
     * Identifiant unique du produit (clé primaire).
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idProduct;

    /**
     * Nom du produit.
     */
    @Column(nullable = false)
    private String name;

    /**
     * Prix du produit.
     */
    @Column(nullable = false)
    private double price;

    /**
     * Quantité disponible en stock.
     */
    @Column(nullable = false)
    private int quantity;
}
