package com.cracckify.ecommerce.services.ServiceImpl;

import com.cracckify.ecommerce.Configurations.RestTemplateConfiguration;
import com.cracckify.ecommerce.models.Product;
import com.cracckify.ecommerce.services.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.ArrayList;
import java.util.List;

@Service
public class ExternalServiceImpl implements ProductService {

    RestClient restClient;

    ExternalServiceImpl(RestClient restClient){
        this.restClient = restClient;
    }


    @Override
    public Product createProduct(Product product) {
        Product createdProduct = restClient.post()
                .uri("/products/")
                .body(product)
                .retrieve()
                .body(Product.class);;

        return createdProduct;
    }

    @Override
    public Product getProductById(Long id) {
        Product product = restClient.get()
                .uri("/products/{id}", id)
                .retrieve()
                .body(Product.class);;

                return product;
    }

    @Override
    public String deleteProductById(Long id) {
        restClient.delete().uri("/products/{id}",id).retrieve().toBodilessEntity();

        return "Product deleted successfully with id: " + String.valueOf(id);
    }

    @Override
    public List<Product> getAllProducts() {
        Product[] products = restClient.get()
                .uri("/products")
                .retrieve()
                .body(Product[].class);

        List<Product> productList = products!=null?List.of(products):List.of();
        return productList;
    }

    @Override
    public Product updateProduct(Product product, Long id) {
        Product updatedProduct = restClient.put()
                .uri("/products/{id}", id)
                .body(product)
                .retrieve()
                .body(Product.class);;
        return updatedProduct;
    }

    @Override
    public Product updateProductById(Product product, Long id) {
        return null;
    }
}
