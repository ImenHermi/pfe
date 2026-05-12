package com.pfe.startup.repository;
import com.pfe.startup.entity.Evaluation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface EvaluationRepository extends JpaRepository<Evaluation, Long> {
    List<Evaluation> findByStartupIncubateurId(Long incId);
    List<Evaluation> findByStartupId(Long startupId);
}