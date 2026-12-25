package com.cracckify.ecommerce.controllers;

import com.cracckify.ecommerce.models.Product;
import com.cracckify.ecommerce.services.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {


    public ProductService productService;

    public ProductController(ProductService productService)
    {
        this.productService = productService;
    }


    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id)
    {
        Product product = productService.getProductById(id);
        return product;
    }

    @PostMapping("/create")
    public Product createProduct(@RequestBody Product product){
        if (product == null)
        {
            return null;
        }

        if (product.getTitle().isEmpty() || product.getPrice() == null)
        {
            return  null;
        }

        return productService.createProduct(product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        return productService.deleteProductById(id);
    }
}
