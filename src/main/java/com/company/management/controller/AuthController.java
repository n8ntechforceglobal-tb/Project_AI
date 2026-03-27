
package com.company.management.controller;

import com.company.management.dto.AuthRequest;
import com.company.management.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService service;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest req) {
        return service.login(req.username, req.password);
    }
}
