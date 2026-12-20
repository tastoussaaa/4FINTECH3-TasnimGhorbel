package tn.esprit.backend.dto;

import java.time.LocalDate;

public record ProjetDetailleDTO(
    Long id,
    String description,
    String technologie,
    Double coutProvisoire,
    LocalDate dateDebut,
    EntityReferenceDTO projet
) {
}
