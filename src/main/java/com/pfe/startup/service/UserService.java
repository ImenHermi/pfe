package com.pfe.startup.service;

import com.pfe.startup.entity.*;
import com.pfe.startup.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PorteurRepository porteurRepository;
    private final IncubateurRepository incubateurRepository;
    private final AdminRepository adminRepository;
    private final ExpertRepository expertRepository;

    public UserService(UserRepository userRepository,
                       PorteurRepository porteurRepository,
                       IncubateurRepository incubateurRepository,
                       AdminRepository adminRepository,
                       ExpertRepository expertRepository) {

        this.userRepository = userRepository;
        this.porteurRepository = porteurRepository;
        this.incubateurRepository = incubateurRepository;
        this.adminRepository = adminRepository;
        this.expertRepository = expertRepository;
    }

    // ===== REGISTER =====

    public User register(User user) {

        return userRepository.save(user);
    }

    // ===== FIND USER =====

    public User findByEmail(String email) {

        return userRepository.findByEmail(email)
                .orElse(null);
    }

    // ===== LOGIN =====

    public User login(String email, String password) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }
}