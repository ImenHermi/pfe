package com.pfe.startup.controller;

import com.pfe.startup.entity.Phase;
import com.pfe.startup.repository.PhaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin("*")
public class PhaseController {

    private final PhaseRepository phaseRepository;

    @PostMapping("/phases")
    public Phase add(@RequestBody Phase phase) {
        return phaseRepository.save(phase);
    }

    @GetMapping("/phases")
    public List<Phase> all() {
        return phaseRepository.findAll();
    }

    @DeleteMapping("/phases/{id}")
    public void delete(@PathVariable Long id) {
        phaseRepository.deleteById(id);
    }
}