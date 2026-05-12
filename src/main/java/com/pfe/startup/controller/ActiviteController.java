package com.pfe.startup.controller;

import com.pfe.startup.entity.Activite;
import com.pfe.startup.repository.ActiviteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incubateur/{incId}/activites")
public class ActiviteController {

    private final ActiviteRepository activiteRepo;
    public ActiviteController(ActiviteRepository a) { activiteRepo = a; }

    @GetMapping
    public ResponseEntity<List<Activite>> getRecent(@PathVariable Long incId) {
        return ResponseEntity.ok(activiteRepo.findTop10ByIncubateurIdOrderByCreatedAtDesc(incId));
    }
}