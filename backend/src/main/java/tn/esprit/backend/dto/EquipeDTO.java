package tn.esprit.backend.dto;

public record EquipeDTO(
    Long id,
    String nom,
    String specialite,
    EntityReferenceDTO entreprise
) {
}
