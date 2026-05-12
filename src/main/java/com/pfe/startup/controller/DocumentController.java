package com.pfe.startup.controller;

import com.pfe.startup.dto.DocumentDTO;
import com.pfe.startup.service.DocumentService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/incubateur/{incId}/documents")
public class DocumentController {

    private final DocumentService documentService;
    public DocumentController(DocumentService d) { documentService = d; }

    @GetMapping
    public ResponseEntity<List<DocumentDTO>> getAll(
            @PathVariable Long incId,
            @RequestParam(required=false) String statut) {
        return ResponseEntity.ok(documentService.getAll(incId, statut));
    }

    @PostMapping("/upload")
    public ResponseEntity<DocumentDTO> upload(
            @PathVariable Long incId,
            @RequestParam("file") MultipartFile file,
            @RequestParam(required=false) Long startupId) throws IOException {
        return ResponseEntity.ok(documentService.upload(file, incId, startupId));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable Long incId, @PathVariable Long id) throws IOException {
        DocumentDTO doc = documentService.getById(id);
        Path filePath   = Paths.get(documentService.getUploadDir()).resolve(doc.getChemin()).normalize();
        Resource resource = new UrlResource(filePath.toUri());
        if (!resource.exists()) return ResponseEntity.notFound().build();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + doc.getNom() + "\"")
                .body(resource);
    }

    @PatchMapping("/{id}/statut")
    public ResponseEntity<DocumentDTO> updateStatut(
            @PathVariable Long incId, @PathVariable Long id,
            @RequestBody Map<String, String> body) {
        return ResponseEntity.ok(documentService.updateStatut(id, body.get("statut")));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long incId, @PathVariable Long id) {
        documentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}