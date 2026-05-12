package com.pfe.startup.controller;

import com.pfe.startup.dto.*;
import com.pfe.startup.service.EvenementService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incubateur/{incId}/evenements")
public class EvenementController {

    private final EvenementService evenementService;
    public EvenementController(EvenementService e) { evenementService = e; }

    @GetMapping
    public ResponseEntity<List<EvenementDTO>> getAll(@PathVariable Long incId) {
        return ResponseEntity.ok(evenementService.getAll(incId));
    }

    @GetMapping("/upcoming")
    public ResponseEntity<List<EvenementDTO>> getUpcoming(@PathVariable Long incId) {
        return ResponseEntity.ok(evenementService.getUpcoming(incId));
    }

    @PostMapping
    public ResponseEntity<EvenementDTO> create(@PathVariable Long incId, @RequestBody EvenementRequest req) {
        return ResponseEntity.ok(evenementService.create(req, incId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long incId, @PathVariable Long id) {
        evenementService.delete(id);
        return ResponseEntity.noContent().build();
    }
}