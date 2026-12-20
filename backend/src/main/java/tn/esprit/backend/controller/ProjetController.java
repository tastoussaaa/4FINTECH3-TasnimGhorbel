package tn.esprit.backend.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.ProjetDTO;
import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

@RestController
@RequestMapping("/projet")
@AllArgsConstructor
public class ProjetController {

    IProjetService projetService;

    @PostMapping("/add")
    @Transactional
    public Projet addProjet(@RequestBody ProjetDTO dto) {
        Projet item = new Projet();
        applyDTO(dto, item);
        return projetService.addProjet(item);
    }

    @PutMapping("/update")
    @Transactional
    public Projet updateProjet(@RequestBody ProjetDTO dto) {
        if (dto.id() == null) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Missing id");
        }

        Projet item = projetService.getProjetById(dto.id());

        if (item == null) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Entity not found");
        }

        applyDTO(dto, item);
        return projetService.updateProjet(item);
    }

    private void applyDTO(ProjetDTO dto, Projet item) {
        item.setSujet(dto.sujet());
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjet(@PathVariable Long id) {
        projetService.deleteProjet(id);
    }

    @GetMapping("/get/{id}")
    public Projet getProjetById(@PathVariable Long id) {
        return projetService.getProjetById(id);
    }

    @GetMapping("/all")
    public List<Projet> getAllProjets() {
        return projetService.getAllProjets();
    }
}
