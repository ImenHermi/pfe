package com.pfe.startup.controller;

import com.pfe.startup.entity.Incubateur;
import com.pfe.startup.repository.IncubateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/incubateurs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class IncubateurController {

    private final IncubateurRepository incubateurRepository;

    // Ajouter un incubateur
    @PostMapping
    public Incubateur ajouter(@RequestBody Incubateur incubateur) {
        return incubateurRepository.save(incubateur);
    }

    // Afficher tous les incubateurs
    @GetMapping
    public List<Incubateur> afficherTous() {
        return incubateurRepository.findAll();
    }

    // Afficher incubateur par id
    @GetMapping("/{id}")
    public Incubateur afficherParId(@PathVariable Long id) {
        return incubateurRepository.findById(id).orElse(null);
    }

    // Modifier incubateur
    @PutMapping("/{id}")
    public Incubateur modifier(
            @PathVariable Long id,
            @RequestBody Incubateur incubateur
    ) {

        Incubateur i = incubateurRepository.findById(id).orElse(null);

        if (i != null) {
            i.setNom(incubateur.getNom());
            i.setUser(incubateur.getUser());

            return incubateurRepository.save(i);
        }

        return null;
    }

    // Supprimer incubateur
    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        incubateurRepository.deleteById(id);
    }
}