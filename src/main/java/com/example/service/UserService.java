package com.example.service;

import com.example.model.User;
import com.example.repository.UserRepository;
import org.h2.command.ddl.CreateUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public User findByEmail(String email){
        return userRepository.findByEmail(email);
    }

    public void createUser (User user){
        userRepository.save(user);
    }
}
