package com.cracckify.ecommerce.services;


import com.cracckify.ecommerce.models.Product;

import javax.sound.sampled.Port;
import java.util.List;

public interface ProductService {

    Product createProduct(Product product);

    Product getProductById(Long id);

    String deleteProductById(Long id);

    List<Product> getAllProducts();

    Product updateProduct(Product product,Long id);

    Product updateProductById(Product product,Long id);
}
