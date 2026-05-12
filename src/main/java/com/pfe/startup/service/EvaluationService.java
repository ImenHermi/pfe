package com.pfe.startup.service;

import com.pfe.startup.dto.EvaluationDTO;
import com.pfe.startup.dto.EvaluationRequest;
import com.pfe.startup.entity.Evaluation;
import com.pfe.startup.entity.Startup;
import com.pfe.startup.entity.User;
import com.pfe.startup.repository.EvaluationRepository;
import com.pfe.startup.repository.StartupRepository;
import com.pfe.startup.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EvaluationService {

    private final EvaluationRepository evalRepo;
    private final StartupRepository    startupRepo;
    private final UserRepository       userRepo;

    public EvaluationService(EvaluationRepository e, StartupRepository s, UserRepository u) {
        evalRepo = e; startupRepo = s; userRepo = u;
    }

    public List<EvaluationDTO> getByIncubateur(Long incId) {
        return evalRepo.findByStartupIncubateurId(incId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public EvaluationDTO create(EvaluationRequest req, String email) {
        Startup s = startupRepo.findById(req.getStartupId())
                .orElseThrow(() -> new RuntimeException("Startup non trouvée"));
        User u = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        int avg = avg(req.getScoreIA(), req.getScoreMarket(),
                req.getScoreTeam(), req.getScoreTech(), req.getScoreFinance());
        s.setAiScore(avg);
        startupRepo.save(s);

        return toDTO(evalRepo.save(Evaluation.builder()
                .startup(s).evaluateur(u)
                .scoreIA(req.getScoreIA()).scoreMarket(req.getScoreMarket())
                .scoreTeam(req.getScoreTeam()).scoreTech(req.getScoreTech())
                .scoreFinance(req.getScoreFinance())
                .commentaire(req.getCommentaire())
                .statut("terminee").build()));
    }

    public void delete(Long id) { evalRepo.deleteById(id); }

    private int avg(Integer... scores) {
        int sum = 0, count = 0;
        for (Integer sc : scores) if (sc != null) { sum += sc; count++; }
        return count > 0 ? sum / count : 0;
    }

    private EvaluationDTO toDTO(Evaluation e) {
        return EvaluationDTO.builder()
                .id(e.getId()).scoreIA(e.getScoreIA()).scoreMarket(e.getScoreMarket())
                .scoreTeam(e.getScoreTeam()).scoreTech(e.getScoreTech()).scoreFinance(e.getScoreFinance())
                .commentaire(e.getCommentaire()).statut(e.getStatut())
                .startupNom(e.getStartup().getNom()).startupId(e.getStartup().getId())
                .evaluateur(e.getEvaluateur().getEmail())
                .createdAt(e.getCreatedAt() != null
                        ? e.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "")
                .build();
    }
}