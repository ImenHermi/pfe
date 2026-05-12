package com.pfe.startup.controller;

import com.pfe.startup.dto.*;
import com.pfe.startup.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService a) {
        authService = a;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {

        try {
            return ResponseEntity.ok(authService.register(req));

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest()
                    .body("ERREUR REGISTER : " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {

        try {
            return ResponseEntity.ok(authService.login(req));

        } catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity.badRequest()
                    .body("ERREUR LOGIN : " + e.getMessage());
        }
    }
}