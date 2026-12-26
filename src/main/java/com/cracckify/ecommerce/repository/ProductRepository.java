package com.cracckify.ecommerce.repository;

import com.cracckify.ecommerce.models.Product;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;

@Repository
public class ProductRepository {

    HashMap<Long, Product> productDB =  new HashMap<>();

    public Product createProduct(Product product)
    {
        productDB.put(product.getId(),product);
        return product;
    }

    public Product getProductById(Long id)
    {
        return productDB.get(id);
    }

    public String deleteProductById(Long id){
        productDB.remove(id);
        return "Product deleted sucessfully";
    }

    public Product updateProduct(Product product,Long id)
    {
       productDB.put(id,product);
       return product;
    }

    public Product updateProductById(Product product,Long id)
    {
        Product fetchedproduct = productDB.get(id);
        if(product.getDescription()!=null) {
            fetchedproduct.setDescription(product.getDescription());
        }
        if(product.getPrice()!=null) {
            fetchedproduct.setPrice(product.getPrice());
        }
        if(product.getTitle()!=null) {
            fetchedproduct.setTitle(product.getTitle());
        }
        return fetchedproduct;
    }

    public List<Product> getAllProducts() {
        return List.copyOf(productDB.values());
    }
}

