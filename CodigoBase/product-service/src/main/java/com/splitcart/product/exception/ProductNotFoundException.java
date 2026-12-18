package com.splitcart.product.exception;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String id) {
        super("Producto con id: " + id + " no encontrado");
    }
}
