package com.cracckify.ecommerce.services;


import com.cracckify.ecommerce.models.Product;

public interface ProductService {

    Product createProduct(Product product);

    Product getProductById(Long id);

    String deleteProductById(Long id);
}
