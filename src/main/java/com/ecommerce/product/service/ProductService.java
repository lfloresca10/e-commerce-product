package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;

import java.util.List;
import java.util.Optional;

public interface ProductService {
    ProductResponse createProduct(ProductRequest productRequest);
    List<ProductResponse> fetchProducts();
    Optional<ProductResponse> fetchProduct(Long id);
    boolean deleteProduct(Long id);
    boolean updateProduct(Long id, ProductRequest productRequest);
    List<ProductResponse> searchProducts(String keyword);
    List<ProductResponse> activeProducts();
}
