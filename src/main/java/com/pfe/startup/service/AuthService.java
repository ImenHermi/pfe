package com.pfe.startup.service;

import com.pfe.startup.dto.AuthResponse;
import com.pfe.startup.dto.LoginRequest;
import com.pfe.startup.dto.RegisterRequest;
import com.pfe.startup.entity.Incubateur;
import com.pfe.startup.entity.User;
import com.pfe.startup.repository.IncubateurRepository;
import com.pfe.startup.repository.UserRepository;
import com.pfe.startup.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository       userRepo;
    private final IncubateurRepository incubateurRepo;
    private final PasswordEncoder      encoder;
    private final JwtService           jwtService;

    public AuthService(UserRepository u, IncubateurRepository i,
                       PasswordEncoder e, JwtService j) {
        userRepo = u; incubateurRepo = i; encoder = e; jwtService = j;
    }

    public AuthResponse register(RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail()))
            throw new RuntimeException("Cet email est déjà utilisé");

        User user = new User();
        if ("INCUBATEUR".equals(req.getRole())) {
            user.setNom(req.getNomOrganisation());
        } else {
            user.setNom(req.getNom());
        }
        user.setPrenom(
                req.getPrenom() != null ? req.getPrenom() : ""
        );
        user.setEmail(req.getEmail());
        user.setPassword(encoder.encode(req.getPassword()));
        user.setRole(req.getRole() != null ? req.getRole().toUpperCase() : "PORTEUR");
        userRepo.save(user);

        Long userId = user.getId();
        if ("INCUBATEUR".equals(user.getRole())) {
            Incubateur inc = new Incubateur();
            inc.setNom(user.getNom() + " " + (user.getPrenom() != null ? user.getPrenom() : ""));
            inc.setUser(user);
            incubateurRepo.save(inc);
            userId = inc.getId();
        }

        String token = jwtService.generateToken(user);
        return new AuthResponse(token, user.getRole(), user.getEmail(), userId);
    }

    public AuthResponse login(LoginRequest req) {
        User user = userRepo.findByEmail(req.getEmail())
                .orElseThrow(() -> new RuntimeException("Email ou mot de passe incorrect"));

        if (!encoder.matches(req.getPassword(), user.getPassword()))
            throw new RuntimeException("Email ou mot de passe incorrect");

        String token = jwtService.generateToken(user);

        Long userId = user.getId();
        if ("INCUBATEUR".equals(user.getRole())) {
            userId = incubateurRepo.findByUserId(user.getId())
                    .map(Incubateur::getId)
                    .orElse(user.getId());
        }

        return new AuthResponse(token, user.getRole(), user.getEmail(), userId);
    }
}