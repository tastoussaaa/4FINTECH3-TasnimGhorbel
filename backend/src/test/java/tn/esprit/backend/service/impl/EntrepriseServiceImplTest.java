package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EntrepriseServiceImplTest {

    private final EntrepriseRepository entrepriseRepository =
        mock(EntrepriseRepository.class);

    private final EntrepriseServiceImpl service =
        new EntrepriseServiceImpl(entrepriseRepository);

    @Test
    void addEntrepriseShouldSaveEntity() {
        Entreprise item = mock(Entreprise.class);
        when(entrepriseRepository.save(item)).thenReturn(item);

        assertSame(item, service.addEntreprise(item));
        verify(entrepriseRepository).save(item);
    }

    @Test
    void updateEntrepriseShouldSaveEntity() {
        Entreprise item = mock(Entreprise.class);
        when(entrepriseRepository.save(item)).thenReturn(item);

        assertSame(item, service.updateEntreprise(item));
        verify(entrepriseRepository).save(item);
    }

    @Test
    void deleteShouldCallRepository() {
        service.deleteEntreprise(1L);
        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        Entreprise item = mock(Entreprise.class);
        when(entrepriseRepository.findById(1L))
            .thenReturn(Optional.of(item));

        assertSame(item, service.getEntrepriseById(1L));
        verify(entrepriseRepository).findById(1L);
    }

    @Test
    void getByIdShouldReturnNullWhenMissing() {
        when(entrepriseRepository.findById(99L))
            .thenReturn(Optional.empty());

        assertNull(service.getEntrepriseById(99L));
        verify(entrepriseRepository).findById(99L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<Entreprise> items =
            List.of(mock(Entreprise.class));

        when(entrepriseRepository.findAll()).thenReturn(items);

        assertSame(items, service.getAllEntreprises());
        verify(entrepriseRepository).findAll();
    }
}
