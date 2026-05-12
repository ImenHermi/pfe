package com.pfe.startup.repository;
import com.pfe.startup.entity.Activite;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ActiviteRepository extends JpaRepository<Activite, Long> {
    List<Activite> findTop10ByIncubateurIdOrderByCreatedAtDesc(Long incId);
}