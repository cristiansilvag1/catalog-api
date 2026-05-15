package com.ecommerce.catalog.service;

import com.ecommerce.catalog.dto.PagedResponseDTO;
import com.ecommerce.catalog.dto.ProductRequestDTO;
import com.ecommerce.catalog.dto.ProductResponseDTO;
import org.springframework.data.domain.Pageable;

public interface ProductService {
    PagedResponseDTO<ProductResponseDTO> getAllProducts(Pageable pageable);
    ProductResponseDTO getProductById(Long id);
    ProductResponseDTO createProduct(ProductRequestDTO dto);
    ProductResponseDTO updateProduct(Long id, ProductRequestDTO dto);
    void deleteProduct(Long id);
}
