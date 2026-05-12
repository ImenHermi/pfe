package com.pfe.startup.controller;

import com.pfe.startup.dto.*;
import com.pfe.startup.service.StartupService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/incubateur/{incId}/startups")
public class StartupController {

    private final StartupService startupService;
    public StartupController(StartupService s) { startupService = s; }

    @GetMapping
    public ResponseEntity<List<StartupDTO>> getAll(
            @PathVariable Long incId,
            @RequestParam(required=false) String statut,
            @RequestParam(required=false) String search) {
        return ResponseEntity.ok(startupService.getAll(incId, statut, search));
    }

    @GetMapping("/{id}")
    public ResponseEntity<StartupDTO> getOne(@PathVariable Long incId, @PathVariable Long id) {
        return ResponseEntity.ok(startupService.getById(id));
    }

    @PostMapping
    public ResponseEntity<StartupDTO> create(@PathVariable Long incId, @RequestBody StartupRequest req) {
        return ResponseEntity.ok(startupService.create(req, incId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StartupDTO> update(@PathVariable Long incId, @PathVariable Long id, @RequestBody StartupRequest req) {
        return ResponseEntity.ok(startupService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long incId, @PathVariable Long id) {
        startupService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/stats")
    public ResponseEntity<DashboardStatsDTO> stats(@PathVariable Long incId) {
        return ResponseEntity.ok(startupService.getStats(incId));
    }
}