package com.ofcsurvey.ofcsurvey.controller;




import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ofcsurvey.ofcsurvey.DTO.AuthRequest;
import com.ofcsurvey.ofcsurvey.DTO.AuthResponse;
import com.ofcsurvey.ofcsurvey.service.AuthService;


@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public String register(@RequestBody AuthRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest request) {
        return authService.login(request);
    }
}


