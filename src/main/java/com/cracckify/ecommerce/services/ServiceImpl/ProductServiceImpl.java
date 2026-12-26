package com.cracckify.ecommerce.services.ServiceImpl;

import com.cracckify.ecommerce.models.Product;
import com.cracckify.ecommerce.repository.ProductRepository;
import com.cracckify.ecommerce.services.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    public ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.createProduct(product);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.getProductById(id);
    }

    @Override
    public String deleteProductById(Long id){
        return productRepository.deleteProductById(id);
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.getAllProducts();
    }

    @Override
    public Product updateProduct(Product product,Long id) {
        product.setId(id);
        return productRepository.updateProduct(product,id);
    }

    @Override
    public Product updateProductById(Product product, Long id) {
        product.setId(id);
        return productRepository.updateProductById(product,id);
    }
}
