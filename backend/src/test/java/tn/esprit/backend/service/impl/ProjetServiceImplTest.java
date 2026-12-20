package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetServiceImplTest {

    private final ProjetRepository projetRepository =
        mock(ProjetRepository.class);

    private final ProjetServiceImpl service =
        new ProjetServiceImpl(projetRepository);

    @Test
    void addProjetShouldSaveEntity() {
        Projet item = mock(Projet.class);
        when(projetRepository.save(item)).thenReturn(item);

        assertSame(item, service.addProjet(item));
        verify(projetRepository).save(item);
    }

    @Test
    void updateProjetShouldSaveEntity() {
        Projet item = mock(Projet.class);
        when(projetRepository.save(item)).thenReturn(item);

        assertSame(item, service.updateProjet(item));
        verify(projetRepository).save(item);
    }

    @Test
    void deleteShouldCallRepository() {
        service.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        Projet item = mock(Projet.class);
        when(projetRepository.findById(1L))
            .thenReturn(Optional.of(item));

        assertSame(item, service.getProjetById(1L));
        verify(projetRepository).findById(1L);
    }

    @Test
    void getByIdShouldReturnNullWhenMissing() {
        when(projetRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertNull(service.getProjetById(99L));
        verify(projetRepository).findById(99L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<Projet> items =
            List.of(mock(Projet.class));

        when(projetRepository.findAll()).thenReturn(items);

        assertSame(items, service.getAllProjets());
        verify(projetRepository).findAll();
    }
}
