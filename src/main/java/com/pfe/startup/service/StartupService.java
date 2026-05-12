package com.pfe.startup.service;

import com.pfe.startup.dto.DashboardStatsDTO;
import com.pfe.startup.dto.SecteurStatDTO;
import com.pfe.startup.dto.StartupDTO;
import com.pfe.startup.dto.StartupRequest;
import com.pfe.startup.entity.Activite;
import com.pfe.startup.entity.Incubateur;
import com.pfe.startup.entity.Startup;
import com.pfe.startup.repository.ActiviteRepository;
import com.pfe.startup.repository.IncubateurRepository;
import com.pfe.startup.repository.StartupRepository;
import org.springframework.stereotype.Service;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class StartupService {

    private final StartupRepository    startupRepo;
    private final IncubateurRepository incubateurRepo;
    private final ActiviteRepository   activiteRepo;

    private static final String[] COLORS = {
            "#7c3aed","#3b82f6","#10b981","#f59e0b","#ec4899","#6366f1","#f43f5e","#14b8a6"
    };

    public StartupService(StartupRepository s, IncubateurRepository i, ActiviteRepository a) {
        startupRepo = s; incubateurRepo = i; activiteRepo = a;
    }

    public List<StartupDTO> getAll(Long incId, String statut, String search) {
        List<Startup> list;
        if (search != null && !search.isBlank())
            list = startupRepo.search(incId, search);
        else if (statut != null && !statut.equals("tous"))
            list = startupRepo.findByIncubateurIdAndStatut(incId, statut);
        else
            list = startupRepo.findByIncubateurId(incId);
        return list.stream().map(this::toDTO).collect(Collectors.toList());
    }

    public StartupDTO getById(Long id) {
        return toDTO(startupRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Startup non trouvée : " + id)));
    }

    public StartupDTO create(StartupRequest req, Long incId) {
        Incubateur inc = incubateurRepo.findById(incId)
                .orElseThrow(() -> new RuntimeException("Incubateur non trouvé : " + incId));

        String ini = Arrays.stream((req.getNom() != null ? req.getNom() : "S").split("\\s+"))
                .map(w -> String.valueOf(w.charAt(0)).toUpperCase())
                .limit(2).collect(Collectors.joining());

        long count = startupRepo.findByIncubateurId(incId).size();
        String color = COLORS[(int)(count % COLORS.length)];

        Startup s = Startup.builder()
                .nom(req.getNom())
                .fondateur(req.getFondateur())
                .secteur(req.getSecteur() != null ? req.getSecteur() : "Autre")
                .phase(req.getPhase()     != null ? req.getPhase()   : "Idéation")
                .progress(req.getProgress() != null ? req.getProgress() : 10)
                .aiScore(req.getAiScore()   != null ? req.getAiScore()  : 50)
                .statut(req.getStatut()     != null ? req.getStatut()   : "en_attente")
                .description(req.getDescription())
                .couleur(color)
                .initiales(ini)
                .incubateur(inc)
                .build();

        startupRepo.save(s);
        logActivite(inc, "Nouvelle startup : " + s.getNom(), "creation", "#7c3aed");
        return toDTO(s);
    }

    public StartupDTO update(Long id, StartupRequest req) {
        Startup s = startupRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Startup non trouvée : " + id));
        if (req.getNom()         != null) s.setNom(req.getNom());
        if (req.getFondateur()   != null) s.setFondateur(req.getFondateur());
        if (req.getSecteur()     != null) s.setSecteur(req.getSecteur());
        if (req.getPhase()       != null) s.setPhase(req.getPhase());
        if (req.getProgress()    != null) s.setProgress(req.getProgress());
        if (req.getAiScore()     != null) s.setAiScore(req.getAiScore());
        if (req.getStatut()      != null) s.setStatut(req.getStatut());
        if (req.getDescription() != null) s.setDescription(req.getDescription());
        logActivite(s.getIncubateur(), "Startup modifiée : " + s.getNom(), "modification", "#3b82f6");
        return toDTO(startupRepo.save(s));
    }

    public void delete(Long id) {
        Startup s = startupRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Startup non trouvée : " + id));
        logActivite(s.getIncubateur(), "Startup supprimée : " + s.getNom(), "suppression", "#ef4444");
        startupRepo.deleteById(id);
    }

    public DashboardStatsDTO getStats(Long incId) {
        long total    = startupRepo.findByIncubateurId(incId).size();
        long actives  = startupRepo.countByIncubateurIdAndStatut(incId, "actif");
        long attente  = startupRepo.countByIncubateurIdAndStatut(incId, "en_attente");
        long termines = startupRepo.countByIncubateurIdAndStatut(incId, "termine");
        Double avg    = startupRepo.avgAiScore(incId);

        List<SecteurStatDTO> secteurs = new ArrayList<>();
        for (Object[] row : startupRepo.countBySecteur(incId)) {
            long c = (Long) row[1];
            secteurs.add(new SecteurStatDTO((String) row[0], c,
                    total > 0 ? (int) Math.round(c * 100.0 / total) : 0));
        }

        return DashboardStatsDTO.builder()
                .totalStartups(total).startupsActives(actives)
                .startupsEnAttente(attente).startupsTerminees(termines)
                .scoreIAMoyen(avg != null ? Math.round(avg * 10.0) / 10.0 : 0)
                .secteurs(secteurs).build();
    }

    private void logActivite(Incubateur inc, String texte, String type, String couleur) {
        if (inc == null) return;
        activiteRepo.save(Activite.builder()
                .texte(texte).type(type).couleur(couleur).incubateur(inc).build());
    }

    private StartupDTO toDTO(Startup s) {
        Map<String,String> labels = Map.of(
                "actif","Actif","en_attente","En attente","termine","Terminé");
        return StartupDTO.builder()
                .id(s.getId()).nom(s.getNom()).fondateur(s.getFondateur())
                .secteur(s.getSecteur()).phase(s.getPhase())
                .progress(s.getProgress()).aiScore(s.getAiScore())
                .statut(s.getStatut())
                .statusLabel(labels.getOrDefault(s.getStatut(), s.getStatut()))
                .couleur(s.getCouleur()).initiales(s.getInitiales())
                .description(s.getDescription())
                .createdAt(s.getCreatedAt() != null
                        ? s.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")) : "")
                .build();
    }
}