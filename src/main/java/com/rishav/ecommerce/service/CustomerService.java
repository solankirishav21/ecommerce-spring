package com.rishav.ecommerce.service;

import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Customer;

import java.util.List;

public interface CustomerService {
    public Customer saveCustomer(Customer customer);

    public List<Customer> getCustomer();

    public Customer getCustomerById(Long id) throws CustomerNotFoundException;

    public Customer updateCustomerDetails(Long id, Customer customer)throws CustomerNotFoundException;

    public void deleteCustomer(Long id);
}
