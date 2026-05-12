package com.pfe.startup.repository;
import com.pfe.startup.entity.Startup;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface StartupRepository extends JpaRepository<Startup, Long> {
    List<Startup> findByIncubateurId(Long incId);
    List<Startup> findByIncubateurIdAndStatut(Long incId, String statut);
    long countByIncubateurIdAndStatut(Long incId, String statut);
    @Query("SELECT s FROM Startup s WHERE s.incubateur.id=:incId AND (LOWER(s.nom) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(s.fondateur) LIKE LOWER(CONCAT('%',:q,'%')) OR LOWER(s.secteur) LIKE LOWER(CONCAT('%',:q,'%')))")
    List<Startup> search(@Param("incId") Long incId, @Param("q") String q);
    @Query("SELECT AVG(s.aiScore) FROM Startup s WHERE s.incubateur.id=:incId")
    Double avgAiScore(@Param("incId") Long incId);
    @Query("SELECT s.secteur, COUNT(s) FROM Startup s WHERE s.incubateur.id=:incId GROUP BY s.secteur")
    List<Object[]> countBySecteur(@Param("incId") Long incId);
}