package com.rishav.ecommerce.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @NotBlank(message = "Name is a required field")
    private String name;

    @NotBlank(message = "Address is a required field")
    private String address;

    @Column(unique = true)
    @NotBlank(message = "email is required field")
    @Email
    private String email;

    @NotBlank(message = "Mobile number is a required field.")
    private String contactNo;

    @OneToMany(mappedBy = "customer",
            cascade = CascadeType.ALL)
    private List<Order> orders;

}
