package com.rishav.ecommerce.service;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Product;
import com.rishav.ecommerce.model.Customer;
import com.rishav.ecommerce.model.Product;
import com.rishav.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
public class ProductServiceImpl implements ProductService{

    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    @Override
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @Override
    public Product getProductById(Long id) throws CustomerNotFoundException {
        Optional<Product> product = productRepository.findById(id);

        if(!product.isPresent()){
            throw new CustomerNotFoundException("Product Not Found");
        }
        return product.get();
    }

    @Override
    public Product updateProductDetails(Long id, Product product) throws CustomerNotFoundException {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new CustomerNotFoundException("Product Not Found"));

        if(Objects.nonNull(product.getProductName())&&
                !"".equalsIgnoreCase(product.getProductName())){
            existingProduct.setProductName(product.getProductName());
        }if(Objects.nonNull(product.getProductDesc())&&
                !"".equalsIgnoreCase(product.getProductDesc())){
            existingProduct.setProductDesc(product.getProductDesc());
        }
        if(Objects.nonNull(product.getQuantity())){
            existingProduct.setQuantity(product.getQuantity());
        }
        if(Objects.nonNull(product.getPrice())){
            existingProduct.setPrice(product.getPrice());
        }
        if(Objects.nonNull(product.getCategory())){
            existingProduct.setCategory(product.getCategory());
        }

        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) throws CustomerNotFoundException {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(()-> new CustomerNotFoundException("Product Not Found"));

        productRepository.deleteById(id);
    }

}
