package com.rishav.ecommerce.service;


import com.rishav.ecommerce.error.CustomerNotFoundException;
import com.rishav.ecommerce.model.Customer;
import org.springframework.stereotype.Service;
import com.rishav.ecommerce.repository.CustomerRepository;

import java.util.*;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    @Override
    public Customer saveCustomer(Customer customer){
        return customerRepository.save(customer);
    }
    @Override
    public List<Customer> getCustomer(){
        return customerRepository.findAll();
    }


    @Override
    public Customer getCustomerById(Long id) throws CustomerNotFoundException {
        Optional<Customer> customer = customerRepository.findById(id);

        if(!customer.isPresent()){
            throw new CustomerNotFoundException("Customer is not registered!");
        }
        return customer.get();
    }
    @Override
    public Customer updateCustomerDetails(Long id, Customer newDetails) throws CustomerNotFoundException {

        Customer existingCustomer = customerRepository.findById(id)
                .orElseThrow(() ->  new CustomerNotFoundException("No user to update"));

        if(Objects.nonNull(newDetails.getName())&&
            !"".equalsIgnoreCase(newDetails.getName())){
            existingCustomer.setName(newDetails.getName());
        }
        if(Objects.nonNull(newDetails.getEmail()) &&
            !"".equalsIgnoreCase(newDetails.getEmail())){
            existingCustomer.setEmail(newDetails.getEmail());
        }
        if(Objects.nonNull(newDetails.getAddress()) &&
            !"".equalsIgnoreCase(newDetails.getAddress())){
            existingCustomer.setAddress(newDetails.getAddress());
        }
        if(Objects.nonNull(newDetails.getContactNo()) &&
            !"".equalsIgnoreCase(newDetails.getContactNo())){
            existingCustomer.setContactNo(newDetails.getContactNo());
        }

        return customerRepository.save(existingCustomer);
    }

    public void deleteCustomer(Long id){
        customerRepository.deleteById(id);
    }
}
