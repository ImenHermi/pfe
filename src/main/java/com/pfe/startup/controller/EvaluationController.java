package com.pfe.startup.controller;

import com.pfe.startup.dto.*;
import com.pfe.startup.service.EvaluationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incubateur/{incId}/evaluations")
public class EvaluationController {

    private final EvaluationService evaluationService;
    public EvaluationController(EvaluationService e) { evaluationService = e; }

    @GetMapping
    public ResponseEntity<List<EvaluationDTO>> getAll(@PathVariable Long incId) {
        return ResponseEntity.ok(evaluationService.getByIncubateur(incId));
    }

    @PostMapping
    public ResponseEntity<EvaluationDTO> create(
            @PathVariable Long incId,
            @RequestBody EvaluationRequest req,
            Authentication auth) {
        return ResponseEntity.ok(evaluationService.create(req, auth.getName()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long incId, @PathVariable Long id) {
        evaluationService.delete(id);
        return ResponseEntity.noContent().build();
    }
}