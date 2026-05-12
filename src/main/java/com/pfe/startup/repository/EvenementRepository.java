package com.pfe.startup.repository;
import com.pfe.startup.entity.Evenement;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;
public interface EvenementRepository extends JpaRepository<Evenement, Long> {
    List<Evenement> findByIncubateurIdOrderByDateAsc(Long incId);
    List<Evenement> findByIncubateurIdAndDateGreaterThanEqualOrderByDateAsc(Long incId, LocalDate date);
}