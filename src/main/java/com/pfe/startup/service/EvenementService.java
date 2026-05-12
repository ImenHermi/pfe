package com.pfe.startup.service;

import com.pfe.startup.dto.EvenementDTO;
import com.pfe.startup.dto.EvenementRequest;
import com.pfe.startup.entity.Evenement;
import com.pfe.startup.entity.Incubateur;
import com.pfe.startup.repository.EvenementRepository;
import com.pfe.startup.repository.IncubateurRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

@Service
public class EvenementService {

    private final EvenementRepository  evenementRepo;
    private final IncubateurRepository incubateurRepo;

    public EvenementService(EvenementRepository e, IncubateurRepository i) {
        evenementRepo = e; incubateurRepo = i;
    }

    public List<EvenementDTO> getAll(Long incId) {
        return evenementRepo.findByIncubateurIdOrderByDateAsc(incId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public List<EvenementDTO> getUpcoming(Long incId) {
        return evenementRepo
                .findByIncubateurIdAndDateGreaterThanEqualOrderByDateAsc(incId, LocalDate.now())
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    public EvenementDTO create(EvenementRequest req, Long incId) {
        Incubateur inc = incubateurRepo.findById(incId)
                .orElseThrow(() -> new RuntimeException("Incubateur non trouvé : " + incId));
        if (req.getTitre() == null || req.getTitre().isBlank())
            throw new RuntimeException("Le titre est requis");
        if (req.getDate() == null)
            throw new RuntimeException("La date est requise");

        Evenement e = Evenement.builder()
                .titre(req.getTitre().trim())
                .type(req.getType() != null ? req.getType() : "workshop")
                .date(req.getDate())
                .heureDebut(req.getHeureDebut())
                .heureFin(req.getHeureFin())
                .lieu(req.getLieu())
                .description(req.getDescription())
                .incubateur(inc)
                .build();

        return toDTO(evenementRepo.save(e));
    }

    public void delete(Long id) { evenementRepo.deleteById(id); }

    private EvenementDTO toDTO(Evenement e) {
        String month = e.getDate()
                .format(DateTimeFormatter.ofPattern("MMM", Locale.FRENCH));
        month = month.substring(0,1).toUpperCase() + month.substring(1);
        String typeLabel = switch (e.getType() != null ? e.getType() : "") {
            case "workshop"  -> "Workshop";
            case "pitch"     -> "Pitch";
            case "reunion"   -> "Réunion";
            case "formation" -> "Formation";
            default          -> e.getType() != null ? e.getType() : "";
        };
        return EvenementDTO.builder()
                .id(e.getId()).titre(e.getTitre()).type(e.getType()).typeLabel(typeLabel)
                .date(e.getDate().toString()).day(String.valueOf(e.getDate().getDayOfMonth()))
                .month(month)
                .heureDebut(e.getHeureDebut() != null ? e.getHeureDebut().toString() : "")
                .heureFin(e.getHeureFin()     != null ? e.getHeureFin().toString()   : "")
                .lieu(e.getLieu()).description(e.getDescription())
                .build();
    }
}