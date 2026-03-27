
package com.company.management.service;

import com.company.management.config.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private JwtUtil jwtUtil;

    public String login(String username, String password) {
        if ("admin".equals(username) && "admin123".equals(password)) {
            return jwtUtil.generateToken(username, "ADMIN");
        }
        if ("user".equals(username) && "user123".equals(password)) {
            return jwtUtil.generateToken(username, "USER");
        }
        throw new RuntimeException("Invalid credentials");
    }
}
