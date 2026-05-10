package com.rishav.ecommerce.controller;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Product;
import com.rishav.ecommerce.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class ProductController {

    private ProductService productService;

    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @PostMapping("/product")
    public Product saveProduct(@Valid @RequestBody Product product){
        return productService.saveProduct(product);
    }

    @GetMapping("/products")
    public List<Product> getProducts(){
        return productService.getProducts();
    }

    @GetMapping("/product/{id}")
    public Product getProductById(@PathVariable("id") Long id) throws CustomerNotFoundException{
        return productService.getProductById(id);
    }

    @PutMapping("/product/{id}")
    public Product updateProductDetails (@PathVariable("id") Long id,
                                         @RequestBody Product product)throws CustomerNotFoundException{
        return productService.updateProductDetails(id, product);
    }

    @DeleteMapping("/product/{id}")
    public String deleteProduct(@PathVariable("id") Long id) throws CustomerNotFoundException{
        productService.deleteProduct(id);
        return "Product Deleted Successfully";
    }
}
