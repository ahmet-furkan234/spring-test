package com.example.service;

import com.example.model.User;
import com.example.model.routes.LoginRequest;
import com.example.model.routes.RegisterRequest;
import com.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UserRepository userRepository;
    public void register(RegisterRequest request){

        if (request.getName() == null || request.getName().equals("") && request.getPassword() == null || request.getPassword().equals("") && request.getEmail() == null || request.getEmail().equals(""))  {
            System.out.println("Bad Request");
            throw new RuntimeException("Bad Request");
        }

        User exists = userRepository.findByEmail(request.getEmail());
        if(exists!=null){
            System.out.println("User already exists");
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        userRepository.save(user);
    }
    public void login(LoginRequest request){
        if ( request.getPassword() == null || request.getPassword().equals("") && request.getEmail() == null || request.getEmail().equals(""))  {
            System.out.println("Bad Request");
            throw new RuntimeException("Bad Request");
        }

        User exists = userRepository.findByEmail(request.getEmail());
        if(exists==null){
            System.out.println("User not found");
            throw new RuntimeException("User not found");
        }

        if (exists.getPassword().equals(request.getPassword())){
            System.out.println("Login successful");
        }
        else {
            System.out.println("Wrong password");
        }
    }

}
