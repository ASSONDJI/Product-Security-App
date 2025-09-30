package com.example.INAF.Security.Product.Application.ServiceImpl;

import com.example.INAF.Security.Product.Api.Dto.ProductRequestDto;
import com.example.INAF.Security.Product.Api.Dto.ProductResponseDto;
import com.example.INAF.Security.Product.Application.Exception.ProductNotFoundException;
import com.example.INAF.Security.Product.Application.Service.ProductService;
import com.example.INAF.Security.Product.Domain.ProductModel;
import com.example.INAF.Security.Product.Infrastructure.ProductRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

/**
 * Implémentation de {@link ProductService} pour la gestion des produits.
 */
@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ProductResponseDto createProduct(ProductRequestDto dto) {
        ProductModel product = new ProductModel();
        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setQuantity(dto.quantity());

        ProductModel saved = productRepository.save(product);
        return toDto(saved);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Page<ProductResponseDto> getProduct(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<ProductModel> products = productRepository.findAll(pageable);

        return new PageImpl<>(
                products.getContent()
                        .stream()
                        .map(this::toDto)
                        .collect(Collectors.toList()),
                pageable,
                products.getTotalElements()
        );
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public ProductResponseDto updateProduct(int id, ProductRequestDto dto) {
        ProductModel product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produit non trouvé avec id : " + id));

        product.setName(dto.name());
        product.setPrice(dto.price());
        product.setQuantity(dto.quantity());

        ProductModel updated = productRepository.save(product);
        return toDto(updated);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public boolean deleteProduct(int id) {
        ProductModel product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Produit non trouvé avec id : " + id));

        productRepository.delete(product);
        return true;
    }

    /**
     * Convertit une entité {@link ProductModel} en DTO {@link ProductResponseDto}.
     *
     * @param product entité produit
     * @return DTO réponse produit
     */
    private ProductResponseDto toDto(ProductModel product) {
        return new ProductResponseDto(
                product.getIdProduct(),
                product.getName(),
                product.getPrice(),
                product.getQuantity()
        );
    }
}
