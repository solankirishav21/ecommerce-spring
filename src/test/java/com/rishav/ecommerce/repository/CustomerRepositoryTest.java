package com.rishav.ecommerce.repository;

import com.rishav.ecommerce.model.Customer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private TestEntityManager entityManager;

    private Customer customer1;
    private Customer customer2;
    @BeforeEach
    void setup(){

         customer1 = Customer.builder()
                .name("Rishav")
                .email("abc@gmail.com")
                .address("Bangalore")
                .contactNo("999999999")
                .build();

         customer2 = Customer.builder()
                .name("Rishav")
                .email("abcbre@gmail.com")
                .address("Bangalore")
                .contactNo("999999999")
                .build();

        entityManager.persist(customer1);
        entityManager.persist(customer2);
    }

    @Test
    void whenFindById_thenReturnCustomer(){

        Customer customer =
                customerRepository.findById(1L).get();

        assertThat(customer.getName())
                .isEqualTo("Rishav");
    }

    @Test
    void saveCustomerTest(){
        Customer customer = Customer.builder()
                .name("Rishav")
                .email("a@gmail.com")
                .address("Patna")
                .contactNo("999912332")
                .build();

        Customer savedCustomer = customerRepository.save(customer);

        assertNotNull(savedCustomer);
        assertNotNull(savedCustomer.getUserId());
    }

    @Test
    void fetchAllCustomers(){
//        Customer customer1 = Customer.builder()
//                .name("Rishav")
//                .email("a@gmail.com")
//                .address("Patna")
//                .contactNo("999912332")
//                .build();
//
//        Customer customer2 = Customer.builder()
//                .name("Rishav")
//                .email("abct@gmail.com")
//                .address("Patna")
//                .contactNo("999912332")
//                .build();
//
//        customerRepository.save(customer1);
//        customerRepository.save(customer2);

        List<Customer> customers = customerRepository.findAll();
        assertEquals(2, customers.size());
    }

    @Test
    void fetchCustomerById(){
        Customer customer = customerRepository.findById(customer1.getUserId()).get();

        assertEquals(customer1.getUserId(), customer.getUserId());
        assertEquals(customer.getName(), customer1.getName());
    }

    @Test
    void updateCustomerDetails(){
//        Customer customer = Customer.builder()
//                .name("Rishav")
//                .email("abctrf@gmail.com")
//                .address("Patna")
//                .contactNo("999912332")
//                .build();
//
//        Customer savedCustomer = customerRepository.save(customer);

        customer1.setName("Solanki");
        Customer customer = customerRepository.save(customer1);
        assertEquals("Solanki", customer.getName());
    }
    @Test
    void deleteCustomer(){
        customerRepository.deleteById(customer1.getUserId());

        Optional<Customer> deletedCustomer = customerRepository.findById(customer1.getUserId());
        assertTrue(deletedCustomer.isEmpty());
    }
}