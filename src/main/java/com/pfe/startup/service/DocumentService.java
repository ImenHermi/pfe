package com.pfe.startup.service;

import com.pfe.startup.dto.DocumentDTO;
import com.pfe.startup.entity.Document;
import com.pfe.startup.entity.Incubateur;
import com.pfe.startup.entity.Startup;
import com.pfe.startup.repository.DocumentRepository;
import com.pfe.startup.repository.IncubateurRepository;
import com.pfe.startup.repository.StartupRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class DocumentService {

    private final DocumentRepository   docRepo;
    private final IncubateurRepository incubateurRepo;
    private final StartupRepository    startupRepo;

    @Value("${app.upload.dir:uploads}")
    private String uploadDir;

    public DocumentService(DocumentRepository d, IncubateurRepository i, StartupRepository s) {
        docRepo = d; incubateurRepo = i; startupRepo = s;
    }

    public String getUploadDir() { return uploadDir; }

    public List<DocumentDTO> getAll(Long incId, String statut) {
        List<Document> docs = (statut != null && !statut.equals("tous"))
                ? docRepo.findByIncubateurIdAndStatut(incId, statut)
                : docRepo.findByIncubateurId(incId);
        return docs.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public DocumentDTO getById(Long id) {
        return toDTO(docRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Document non trouvé : " + id)));
    }

    public DocumentDTO upload(MultipartFile file, Long incId, Long startupId) throws IOException {
        Incubateur inc = incubateurRepo.findById(incId)
                .orElseThrow(() -> new RuntimeException("Incubateur non trouvé : " + incId));

        Path dir = Paths.get(uploadDir);
        Files.createDirectories(dir);

        String orig = file.getOriginalFilename() != null ? file.getOriginalFilename() : "fichier";
        String fn   = UUID.randomUUID() + "_" + orig;
        Files.copy(file.getInputStream(), dir.resolve(fn), StandardCopyOption.REPLACE_EXISTING);

        String ext = orig.contains(".")
                ? orig.substring(orig.lastIndexOf('.') + 1).toUpperCase() : "FILE";

        long sz = file.getSize();
        String taille = sz < 1_024       ? sz + " B"
                : sz < 1_048_576   ? String.format("%.1f KB", sz / 1_024.0)
                :                    String.format("%.1f MB", sz / 1_048_576.0);

        Startup startup = (startupId != null)
                ? startupRepo.findById(startupId).orElse(null) : null;

        return toDTO(docRepo.save(Document.builder()
                .nom(orig).type(ext).taille(taille).chemin(fn)
                .statut("soumis").incubateur(inc).startup(startup).build()));
    }

    public DocumentDTO updateStatut(Long id, String statut) {
        Document doc = docRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Document non trouvé : " + id));
        doc.setStatut(statut);
        return toDTO(docRepo.save(doc));
    }

    public void delete(Long id) {
        docRepo.findById(id).ifPresent(doc -> {
            try { Files.deleteIfExists(Paths.get(uploadDir).resolve(doc.getChemin())); }
            catch (IOException ignored) {}
        });
        docRepo.deleteById(id);
    }

    private DocumentDTO toDTO(Document d) {
        return DocumentDTO.builder()
                .id(d.getId()).nom(d.getNom()).type(d.getType()).taille(d.getTaille())
                .chemin(d.getChemin()).statut(d.getStatut())
                .startupNom(d.getStartup() != null ? d.getStartup().getNom() : "-")
                .startupId(d.getStartup()  != null ? d.getStartup().getId()  : null)
                .uploadedAt(d.getUploadedAt() != null
                        ? d.getUploadedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")) : "")
                .build();
    }
}