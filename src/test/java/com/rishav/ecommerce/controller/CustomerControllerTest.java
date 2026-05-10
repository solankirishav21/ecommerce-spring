package com.rishav.ecommerce.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.rishav.ecommerce.model.Customer;
import com.rishav.ecommerce.service.CustomerService;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;

import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private CustomerService customerService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void saveCustomer() throws Exception {

        Customer customer = Customer.builder()
                .userId(1L)
                .name("Rishav")
                .email("abc@gmail.com")
                .address("Bangalore")
                .contactNo("9999999999")
                .build();

        when(customerService.saveCustomer(customer))
                .thenReturn(customer);

        mockMvc.perform(post("/api/v1/customer")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(customer)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("Rishav"));
    }

    @Test
    void getCustomers() throws Exception {

        Customer customer = Customer.builder()
                .userId(1L)
                .name("Rishav")
                .email("abc@gmail.com")
                .address("Bangalore")
                .contactNo("9999999999")
                .build();

        when(customerService.getCustomer())
                .thenReturn(List.of(customer));

        mockMvc.perform(get("/api/v1/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name")
                        .value("Rishav"));
    }

    @Test
    void getCustomerById() throws Exception {

        Customer customer = Customer.builder()
                .userId(1L)
                .name("Rishav")
                .email("abc@gmail.com")
                .address("Bangalore")
                .contactNo("9999999999")
                .build();

        when(customerService.getCustomerById(1L))
                .thenReturn(customer);

        mockMvc.perform(get("/api/v1/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name")
                        .value("Rishav"));
    }

    @Test
    void deleteCustomer() throws Exception {

        mockMvc.perform(delete("/api/v1/user/1"))
                .andExpect(status().isOk());
    }
}