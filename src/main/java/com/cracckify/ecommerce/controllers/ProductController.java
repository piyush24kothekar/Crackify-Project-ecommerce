package com.cracckify.ecommerce.controllers;

import com.cracckify.ecommerce.models.Product;
import com.cracckify.ecommerce.services.ProductService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {


    public ProductService productService;

    ProductController(@Qualifier("externalServiceImpl") ProductService productService)
    {
        this.productService = productService;
    }



    @GetMapping("/{id}")
    public Product getProductById(@PathVariable Long id)
    {
        Product product = productService.getProductById(id);
        return product;
    }

    @PostMapping("")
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

    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,@RequestBody Product product)
    {
        if(id==null)
        {
            return null;
        }

        return productService.updateProduct(product,id);
    }

    @PatchMapping("/{id}")
    public Product updateProductById(@PathVariable Long id,@RequestBody Product product)
    {
        if(id==null)
        {
            return null;
        }

        return productService.updateProductById(product,id);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        return productService.deleteProductById(id);
    }

    @GetMapping
    public List<Product> getAllProducts()
    {
        return productService.getAllProducts();
    }
}
