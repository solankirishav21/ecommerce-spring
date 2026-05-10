package com.rishav.ecommerce.service;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Product;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;

import java.util.List;

public interface ProductService {
    public Product saveProduct(@Valid Product product);

    public List<Product> getProducts();

    public Product getProductById(Long id)throws CustomerNotFoundException;

    public Product updateProductDetails(Long id, Product product) throws CustomerNotFoundException;

    public void deleteProduct(Long id)throws CustomerNotFoundException;
}
