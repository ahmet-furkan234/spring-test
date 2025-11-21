package com.example.service;

import com.example.model.AuthToken;
import com.example.model.User;
import com.example.model.routes.LoginRequest;
import com.example.model.routes.LoginResponse;
import com.example.model.routes.RegisterRequest;
import com.example.repository.AuthTokenRepository;
import com.example.util.DateUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.UUID;

@Service
public class AuthService {
    private static final Logger log = LoggerFactory.getLogger(AuthService.class);
    @Autowired
    private UserService userService;
    @Autowired
    private AuthTokenRepository authTokenRepository;
    public void register(RegisterRequest request){

        if (request.getName() == null || request.getName().equals("") && request.getPassword() == null || request.getPassword().equals("") && request.getEmail() == null || request.getEmail().equals(""))  {
            System.out.println("Bad Request");
            throw new RuntimeException("Bad Request");
        }

        User exists = userService.findByEmail(request.getEmail());
        if(exists!=null){
            System.out.println("User already exists");
            throw new RuntimeException("User already exists");
        }
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());

        userService.createUser(user);
    }
    public LoginResponse login(LoginRequest request){
        if ( request.getPassword() == null || request.getPassword().equals("") && request.getEmail() == null || request.getEmail().equals(""))  {
            System.out.println("Bad Request");
            throw new RuntimeException("Bad Request");
        }

        User user = userService.findByEmail(request.getEmail());
        if(user==null){
            System.out.println("User not found");
            throw new RuntimeException("User not found");
        }

        if (user.getPassword().equals(request.getPassword())){
            System.out.println("Login successful");
        }
        else {
            System.out.println("Wrong password");
        }
        AuthToken authToken = new AuthToken();
        authToken.setToken(UUID.randomUUID().toString());
        authToken.setExpireDate(DateUtils.addHours(new Date(), 3));

        authTokenRepository.save(authToken);

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setToken(authToken.getToken());
        loginResponse.setUser(user);

        return loginResponse;
    }

}
