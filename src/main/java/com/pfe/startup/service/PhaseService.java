package com.pfe.startup.service;

import com.pfe.startup.entity.Phase;
import com.pfe.startup.repository.PhaseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PhaseService {

    private final PhaseRepository repo;

    public List<Phase> getAll() {
        return repo.findAll();
    }

    public Phase create(Phase p) {
        return repo.save(p);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}