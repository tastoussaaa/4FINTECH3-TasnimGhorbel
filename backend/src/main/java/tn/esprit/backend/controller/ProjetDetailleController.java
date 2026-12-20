package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import tn.esprit.backend.entity.Projet;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDetailleDTO;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

@RestController
@RequestMapping("/projet-detaille")
@AllArgsConstructor
public class ProjetDetailleController {

    private final tn.esprit.backend.service.IProjetService projetService;

    IProjetDetailleService projetDetailleService;

    @PostMapping("/add")
    @Transactional
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        ProjetDetaille item = new ProjetDetaille();
        applyDTO(dto, item);
        return projetDetailleService.addProjetDetaille(item);
    }

    @PutMapping("/update")
    @Transactional
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetailleDTO dto) {
        if (dto.id() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Missing id");
        }

        ProjetDetaille item = projetDetailleService.getProjetDetailleById(dto.id());

        if (item == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Entity not found");
        }

        applyDTO(dto, item);
        return projetDetailleService.updateProjetDetaille(item);
    }

    private void applyDTO(ProjetDetailleDTO dto, ProjetDetaille item) {
        item.setDescription(dto.description());
        item.setTechnologie(dto.technologie());
        item.setCoutProvisoire(dto.coutProvisoire());
        item.setDateDebut(dto.dateDebut());
        if (dto.projet() == null) {
            item.setProjet(null);
        } else {
            if (dto.projet().id() == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Missing relation id");
            }
            Projet reference = projetService.getProjetById(dto.projet().id());
            if (reference == null) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Related entity not found");
            }
            item.setProjet(reference);
        }
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }

    @GetMapping("/get/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetsDetailles() {
        return projetDetailleService.getAllProjetsDetailles();
    }

    @GetMapping("/by-projet/{projetId}")
    public List<ProjetDetaille> getProjetDetaillesByProjet(@PathVariable Long projetId) {
        return projetDetailleService.getProjetDetaillesByProjet(projetId);
    }

    @PutMapping("/assign-projet/{projetDetailleId}/{projetId}")
    public ProjetDetaille assignProjetDetailleToProjet(@PathVariable Long projetDetailleId, @PathVariable Long projetId) {
        return projetDetailleService.assignProjetDetailleToProjet(projetDetailleId, projetId);
    }
}
