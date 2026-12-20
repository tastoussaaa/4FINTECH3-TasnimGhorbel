package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.EntrepriseDTO;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

@RestController
@RequestMapping("/entreprise")
@AllArgsConstructor
public class EntrepriseController {

    IEntrepriseService entrepriseService;

    @PostMapping("/add")
    @Transactional
    public Entreprise addEntreprise(@RequestBody EntrepriseDTO dto) {
        Entreprise item = new Entreprise();
        applyDTO(dto, item);
        return entrepriseService.addEntreprise(item);
    }

    @PutMapping("/update")
    @Transactional
    public Entreprise updateEntreprise(@RequestBody EntrepriseDTO dto) {
        if (dto.id() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Missing id");
        }

        Entreprise item = entrepriseService.getEntrepriseById(dto.id());

        if (item == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Entity not found");
        }

        applyDTO(dto, item);
        return entrepriseService.updateEntreprise(item);
    }

    private void applyDTO(EntrepriseDTO dto, Entreprise item) {
        item.setNom(dto.nom());
        item.setAdresse(dto.adresse());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteEntreprise(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }

    @GetMapping("/get/{id}")
    public Entreprise getEntrepriseById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @GetMapping("/all")
    public List<Entreprise> getAllEntreprises() {
        return entrepriseService.getAllEntreprises();
    }
}
