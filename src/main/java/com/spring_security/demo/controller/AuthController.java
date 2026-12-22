package com.spring_security.demo.controller;

import com.spring_security.demo.AppUser;
import com.spring_security.demo.AppUserRepository;
import com.spring_security.demo.RegisterRequest;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepository repository;
    private final PasswordEncoder encoder;

    @Autowired
    public AuthController(AppUserRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody RegisterRequest request) {
        if (repository.findByUsername(request.username()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        repository.save(new AppUser(request.username(), encoder.encode(request.password())));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @GetMapping("/session")
    public String session(HttpServletRequest request) {
        System.out.println("Session ID: " + request.getSession().getId());

        return "Session ID: " +
                request.getSession().getId();
    }
}
