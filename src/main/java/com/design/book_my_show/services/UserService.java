package com.design.book_my_show.services;

import com.design.book_my_show.models.User;
import com.design.book_my_show.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserService {
    private UserRepository repository;
    public User createUser(String username, String password){
        User user = new User(username,password);
        return repository.save(user);

    }
}
