package com.rishav.ecommerce.controller;


import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Customer;
import com.rishav.ecommerce.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @GetMapping
    public String homeController(){
        return "Welcome to Ecomm Home!";
    }
    @PostMapping("/customer")
    public Customer savecustomer(@Valid @RequestBody Customer customer){
        return customerService.saveCustomer(customer);
    }

    @GetMapping("/customers")
    public List<Customer> getCustomers(){
        return customerService.getCustomer();
    }

    @GetMapping("/customer/{id}")
    public Customer getCustomerById (@PathVariable("id") Long id)throws CustomerNotFoundException {
        return customerService.getCustomerById(id);
    }

    @PutMapping("/customer/{id}")
    public Customer updateCustomerDetails(@PathVariable("id") Long id,
                                          @RequestBody Customer customer)throws CustomerNotFoundException{
        return customerService.updateCustomerDetails(id, customer);
    }

    @DeleteMapping("/customer/{id}")
    public String deleteCustomer(@PathVariable("id") Long id){
        customerService.deleteCustomer(id);
        return "Customer Deleted Successfully";

    }
}
