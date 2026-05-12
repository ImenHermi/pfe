package com.pfe.startup.repository;

import com.pfe.startup.entity.Incubateur;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface IncubateurRepository extends JpaRepository<Incubateur, Long> {

    Optional<Incubateur> findByUserId(Long userId);

}