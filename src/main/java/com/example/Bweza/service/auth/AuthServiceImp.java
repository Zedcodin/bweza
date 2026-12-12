package com.example.Bweza.service.auth;

import com.example.Bweza.modal.LoginRequestBody;
import com.example.Bweza.modal.User;
import com.example.Bweza.repository.user.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthServiceImp implements AuthService{

    @Autowired
    UserRepository userRepository;

    @Override
    public User authenticateUser(LoginRequestBody loginRequestBody) {
        String password = loginRequestBody.getPassword();
        Optional<User> authUser = userRepository.findByPassword(password);


        return authUser.orElse(null);
    }

    @Override
    public User createuser(User user) {
        User newUser = userRepository.save(user);
        return newUser;
    }
}
