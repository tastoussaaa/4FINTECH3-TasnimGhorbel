package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipeServiceImplTest {

    private final EquipeRepository equipeRepository =
        mock(EquipeRepository.class);

    private final EntrepriseRepository entrepriseRepository =
        mock(EntrepriseRepository.class);

    private final ProjetRepository projetRepository =
        mock(ProjetRepository.class);

    private final EquipeServiceImpl service =
        new EquipeServiceImpl(equipeRepository, entrepriseRepository, projetRepository);

    @Test
    void addEquipeShouldSaveEntity() {
        Equipe item = mock(Equipe.class);
        when(equipeRepository.save(item)).thenReturn(item);

        assertSame(item, service.addEquipe(item));
        verify(equipeRepository).save(item);
    }

    @Test
    void updateEquipeShouldSaveEntity() {
        Equipe item = mock(Equipe.class);
        when(equipeRepository.save(item)).thenReturn(item);

        assertSame(item, service.updateEquipe(item));
        verify(equipeRepository).save(item);
    }

    @Test
    void deleteShouldCallRepository() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        Equipe item = mock(Equipe.class);
        when(equipeRepository.findById(1L))
            .thenReturn(Optional.of(item));

        assertSame(item, service.getEquipeById(1L));
        verify(equipeRepository).findById(1L);
    }

    @Test
    void getByIdShouldReturnNullWhenMissing() {
        when(equipeRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertNull(service.getEquipeById(99L));
        verify(equipeRepository).findById(99L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<Equipe> items =
            List.of(mock(Equipe.class));

        when(equipeRepository.findAll()).thenReturn(items);

        assertSame(items, service.getAllEquipes());
        verify(equipeRepository).findAll();
    }

    @Test
    void getEquipesByEntrepriseShouldReturnTeams() {
        List<Equipe> items = List.of(mock(Equipe.class));
        when(equipeRepository.findByEntrepriseId(1L))
            .thenReturn(items);

        assertSame(items, service.getEquipesByEntreprise(1L));
        verify(equipeRepository).findByEntrepriseId(1L);
    }

    @Test
    void assignEquipeToEntrepriseShouldSaveAssignment() {
        Equipe equipe = mock(Equipe.class);
        Entreprise entreprise = mock(Entreprise.class);

        when(equipeRepository.findById(1L))
            .thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L))
            .thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.assignEquipeToEntreprise(1L, 2L));

        verify(equipe).setEntreprise(entreprise);
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjetShouldSaveAssignment() {
        Equipe equipe = mock(Equipe.class, RETURNS_DEEP_STUBS);
        Projet projet = mock(Projet.class);

        when(equipeRepository.findById(1L))
            .thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L))
            .thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertSame(equipe, service.assignEquipeToProjet(1L, 2L));

        verify(equipe.getProjets()).add(projet);
        verify(equipeRepository).save(equipe);
    }
}
