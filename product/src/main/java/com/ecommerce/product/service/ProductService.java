package com.ecommerce.product.service;

import com.ecommerce.product.dto.ProductRequest;
import com.ecommerce.product.dto.ProductResponse;
import com.ecommerce.product.model.Product;
import com.ecommerce.product.repository.ProductRepository;
import com.ecommerce.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository repository;

    public ProductResponse createProduct(ProductRequest request) {
        Product product = new Product();
        updateProductFromProductRequest(product, request);
        Product savedProduct = repository.save(product);
        return mapToProductResponse(savedProduct);
    }

    public List<ProductResponse> getAllProducts() {
        return repository.findByActiveTrue().
                stream().map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }

    private ProductResponse mapToProductResponse(Product savedProduct) {
        ProductResponse response = new ProductResponse();
        response.setId(savedProduct.getId());
        response.setActive(savedProduct.getActive());
        response.setCategory(savedProduct.getCategory());
        response.setDescription(savedProduct.getDescription());
        response.setImageUrl(savedProduct.getImageUrl());
        response.setPrice(savedProduct.getPrice());
        response.setName(savedProduct.getName());
        response.setStockQty(savedProduct.getStockQty());
        return response;
    }

    private Product updateProductFromProductRequest(Product product, ProductRequest productRequest) {
        product.setStockQty(productRequest.getStockQty());
        product.setCategory(productRequest.getCategory());
        product.setActive(productRequest.getActive());
        product.setCategory(productRequest.getCategory());
        product.setDescription(productRequest.getDescription());
        product.setImageUrl(productRequest.getImageUrl());
        product.setPrice(productRequest.getPrice());
        product.setName(productRequest.getName());
        return product;
    }

    //how to raise complaint against dell laptop keyboard which is out of service
    public Optional<ProductResponse> updateProduct(Long id, ProductRequest request) {
        return repository.findById(id)
                .map(existingProduct -> {
                    updateProductFromProductRequest(existingProduct, request);
                    Product savedProduct = repository.save(existingProduct);
                    return mapToProductResponse(savedProduct);
                });
    }

    public boolean deleteProduct(Long id) {
        return repository.findById(id)
                .map(product -> {
                    product.setActive(false);
                    repository.save(product);
                    return true;
                }).orElse(false);
    }

    public List<ProductResponse> searchProducts(String keyword) {
        return repository.searchProducts(keyword).stream()
                .map(this::mapToProductResponse)
                .collect(Collectors.toList());
    }
}