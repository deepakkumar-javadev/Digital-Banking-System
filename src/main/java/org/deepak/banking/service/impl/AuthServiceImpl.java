package org.deepak.banking.service.impl;

import org.deepak.banking.dto.AuthResponse;
import org.deepak.banking.dto.LoginRequest;
import org.deepak.banking.dto.RegisterRequest;
import org.deepak.banking.entity.Customer;
import org.deepak.banking.entity.Role;
import org.deepak.banking.exception.DuplicateResourceException;
import org.deepak.banking.repository.CustomerRepository;
import org.deepak.banking.security.JwtUtil;
import org.deepak.banking.service.AuthService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthServiceImpl  implements AuthService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    public AuthServiceImpl(CustomerRepository customerRepository, PasswordEncoder passwordEncoder,
                           AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
    }

    @Override
    @Transactional
    public AuthResponse register(RegisterRequest request) {
        if (customerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already registered: " + request.getEmail());
        }
        Customer customer = new Customer();
        customer.setFullName(request.getFullName());
        customer.setEmail(request.getEmail());
        customer.setPassword(passwordEncoder.encode(request.getPassword()));
        customer.setPhone(request.getPhone());
        customer.setRole(Role.CUSTOMER);
        customerRepository.save(customer);
        return new AuthResponse(jwtUtil.generateToken(customer.getEmail()), customer.getEmail());
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
        return new AuthResponse(jwtUtil.generateToken(request.getEmail()), request.getEmail());
    }

}
