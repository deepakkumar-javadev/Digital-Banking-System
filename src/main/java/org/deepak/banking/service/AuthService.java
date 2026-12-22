package org.deepak.banking.service;

import org.deepak.banking.dto.AuthResponse;
import org.deepak.banking.dto.LoginRequest;
import org.deepak.banking.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);

}
