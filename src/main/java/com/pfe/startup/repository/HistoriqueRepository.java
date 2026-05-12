package com.pfe.startup.repository;

import com.pfe.startup.entity.Historique;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HistoriqueRepository extends JpaRepository<Historique, Long> {
}