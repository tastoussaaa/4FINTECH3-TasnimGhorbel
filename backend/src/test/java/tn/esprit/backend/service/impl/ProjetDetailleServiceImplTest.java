package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetDetailleServiceImplTest {

    private final ProjetDetailleRepository projetDetailleRepository =
        mock(ProjetDetailleRepository.class);

    private final ProjetRepository projetRepository =
        mock(ProjetRepository.class);

    private final ProjetDetailleServiceImpl service =
        new ProjetDetailleServiceImpl(projetDetailleRepository, projetRepository);

    @Test
    void addProjetDetailleShouldSaveEntity() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(projetDetailleRepository.save(item)).thenReturn(item);

        assertSame(item, service.addProjetDetaille(item));
        verify(projetDetailleRepository).save(item);
    }

    @Test
    void updateProjetDetailleShouldSaveEntity() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(projetDetailleRepository.save(item)).thenReturn(item);

        assertSame(item, service.updateProjetDetaille(item));
        verify(projetDetailleRepository).save(item);
    }

    @Test
    void deleteShouldCallRepository() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(projetDetailleRepository.findById(1L))
            .thenReturn(Optional.of(item));

        assertSame(item, service.getProjetDetailleById(1L));
        verify(projetDetailleRepository).findById(1L);
    }

    @Test
    void getByIdShouldReturnNullWhenMissing() {
        when(projetDetailleRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertNull(service.getProjetDetailleById(99L));
        verify(projetDetailleRepository).findById(99L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<ProjetDetaille> items =
            List.of(mock(ProjetDetaille.class));

        when(projetDetailleRepository.findAll()).thenReturn(items);

        assertSame(items, service.getAllProjetsDetailles());
        verify(projetDetailleRepository).findAll();
    }

    @Test
    void getDetailsByProjetShouldReturnDetails() {
        List<ProjetDetaille> items =
            List.of(mock(ProjetDetaille.class));

        when(projetDetailleRepository.findByProjetId(1L))
            .thenReturn(items);

        assertSame(items, service.getProjetDetaillesByProjet(1L));
        verify(projetDetailleRepository).findByProjetId(1L);
    }

    @Test
    void assignDetailToProjetShouldSaveAssignment() {
        ProjetDetaille detail = mock(ProjetDetaille.class);
        Projet projet = mock(Projet.class);

        when(projetDetailleRepository.findById(1L))
            .thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L))
            .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertSame(detail, service.assignProjetDetailleToProjet(1L, 2L));

        verify(detail).setProjet(projet);
        verify(projetDetailleRepository).save(detail);
    }
}
