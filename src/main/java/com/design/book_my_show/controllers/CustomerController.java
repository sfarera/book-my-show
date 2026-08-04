package com.design.book_my_show.controllers;

import com.design.book_my_show.dtos.CreateCustomerDTO;
import com.design.book_my_show.exceptions.InvalidCustomerException;
import com.design.book_my_show.models.Customer;
import com.design.book_my_show.services.CustomerService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customer")
@AllArgsConstructor
public class CustomerController {

    private CustomerService customerService;

    // Get a customer
// GET  /customer/{id}
    @GetMapping("/{id}")
    public Customer getCustomer(@PathVariable Long id) {
        return customerService.getCustomer(id);
    }


    // create a customer
    // POST  / customer
    @PostMapping
    public Customer createCustomer(@RequestBody CreateCustomerDTO request) {
        validate(request);

        return customerService.createCustomer(request);
    }

    private void validate(CreateCustomerDTO request) {
        if (request.getEmail() == null) {
            throw new InvalidCustomerException();
        }
    }
}
