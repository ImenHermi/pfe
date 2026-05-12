package com.pfe.startup.controller;

import com.pfe.startup.entity.Historique;
import com.pfe.startup.repository.HistoriqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/historique")
@CrossOrigin(origins = "http://localhost:4200")
public class HistoriqueController {

    @Autowired
    private HistoriqueRepository repo;

    // 🔹 GET ALL
    @GetMapping
    public List<Historique> getAll() {
        return repo.findAll();
    }

    // 🔹 CREATE
    @PostMapping
    public Historique create(@RequestBody Historique h) {
        h.setDate(LocalDateTime.now());
        return repo.save(h);
    }

    // 🔹 DELETE (optionnel)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}