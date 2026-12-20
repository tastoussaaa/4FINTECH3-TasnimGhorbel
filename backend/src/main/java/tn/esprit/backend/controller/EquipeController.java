package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import tn.esprit.backend.entity.Entreprise;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EquipeDTO;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

@RestController
@RequestMapping("/equipe")
@AllArgsConstructor
public class EquipeController {

    private final tn.esprit.backend.service.IEntrepriseService entrepriseService;

    IEquipeService equipeService;

    @PostMapping("/add")
    @Transactional
    public Equipe addEquipe(@RequestBody EquipeDTO dto) {
        Equipe item = new Equipe();
        applyDTO(dto, item);
        return equipeService.addEquipe(item);
    }

    @PutMapping("/update")
    @Transactional
    public Equipe updateEquipe(@RequestBody EquipeDTO dto) {
        if (dto.id() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Missing id");
        }

        Equipe item = equipeService.getEquipeById(dto.id());

        if (item == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Entity not found");
        }

        applyDTO(dto, item);
        return equipeService.updateEquipe(item);
    }

    private void applyDTO(EquipeDTO dto, Equipe item) {
        item.setNom(dto.nom());
        item.setSpecialite(dto.specialite());
        if (dto.entreprise() == null) {
            item.setEntreprise(null);
        } else {
            if (dto.entreprise().id() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing relation id");
            }
            Entreprise reference = entrepriseService.getEntrepriseById(dto.entreprise().id());
            if (reference == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Related entity not found");
            }
            item.setEntreprise(reference);
        }
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEquipe(@PathVariable Long id) {
        equipeService.deleteEquipe(id);
    }

    @GetMapping("/get/{id}")
    public Equipe getEquipeById(@PathVariable Long id) {
        return equipeService.getEquipeById(id);
    }

    @GetMapping("/all")
    public List<Equipe> getAllEquipes() {
        return equipeService.getAllEquipes();
    }

    @GetMapping("/by-entreprise/{entrepriseId}")
    public List<Equipe> getEquipesByEntreprise(@PathVariable Long entrepriseId) {
        return equipeService.getEquipesByEntreprise(entrepriseId);
    }

    @PutMapping("/assign-entreprise/{equipeId}/{entrepriseId}")
    public Equipe assignEquipeToEntreprise(@PathVariable Long equipeId, @PathVariable Long entrepriseId) {
        return equipeService.assignEquipeToEntreprise(equipeId, entrepriseId);
    }

    @PutMapping("/assign-projet/{equipeId}/{projetId}")
    public Equipe assignEquipeToProjet(@PathVariable Long equipeId, @PathVariable Long projetId) {
        return equipeService.assignEquipeToProjet(equipeId, projetId);
    }
}
