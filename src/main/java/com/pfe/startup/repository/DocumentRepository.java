package com.pfe.startup.repository;
import com.pfe.startup.entity.Document;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByIncubateurId(Long incId);
    List<Document> findByIncubateurIdAndStatut(Long incId, String statut);
}