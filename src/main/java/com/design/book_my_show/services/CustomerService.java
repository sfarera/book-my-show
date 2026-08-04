package com.design.book_my_show.services;

import com.design.book_my_show.dtos.CreateCustomerDTO;
import com.design.book_my_show.exceptions.CustomerNotFoundException;
import com.design.book_my_show.exceptions.EmailAlreadyExistsException;
import com.design.book_my_show.models.Customer;
import com.design.book_my_show.models.Hall;
import com.design.book_my_show.models.User;
import com.design.book_my_show.repositories.CustomerRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
public class CustomerService {

    private CustomerRepository repository;
    private UserService userService;

    public Customer getCustomer(Long id) {
        return repository
                .findById(id)
                .orElseThrow(() -> new CustomerNotFoundException(id));
    }

    public Customer createCustomer(CreateCustomerDTO request) {
        //validate if email is present
        // if exist , throw an error
        String email = request.getEmail();
        Optional<Customer> existingCustomer = repository.findCustomerByEmail(email);
        if (existingCustomer.isPresent()) {
            throw new EmailAlreadyExistsException(email);
        }

        // Create the User
        User user = userService.createUser(request.getUsername(), request.getPassword());
        // Create the customer
        Customer customer = Customer.builder()
                .fullName(request.getFullName())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .city(request.getCity())
                .user(user)
                .build();
        return repository.save(customer);

    }

    public Customer getCustomerInternal(Long id) {
        return repository.findById(id).orElse(null);
    }
}
