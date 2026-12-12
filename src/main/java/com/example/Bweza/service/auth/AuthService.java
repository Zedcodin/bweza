package com.example.Bweza.service.auth;

import com.example.Bweza.modal.LoginRequestBody;
import com.example.Bweza.modal.User;

public interface AuthService {
   public User authenticateUser(LoginRequestBody loginRequestBody);

   public User createuser(User user);
}
