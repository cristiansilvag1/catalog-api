package com.ecommerce.catalog.exception;

public class ProductNotFoundException extends RuntimeException {

    private final Long productId;

    public ProductNotFoundException(Long productId) {
        super("Producto no encontrado con ID: " + productId);
        this.productId = productId;
    }

    public Long getProductId() { return productId; }
}
