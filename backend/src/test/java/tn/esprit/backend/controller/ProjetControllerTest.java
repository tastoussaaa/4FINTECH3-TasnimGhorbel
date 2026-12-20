package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetControllerTest {

    private final IProjetService service =
        mock(IProjetService.class);

    private final ProjetController controller =
        new ProjetController(service);

    @Test
    void addProjetShouldDelegateToService() {
        Projet item = mock(Projet.class);
        when(service.addProjet(item)).thenReturn(item);

        assertSame(item, controller.addProjet(item));
        verify(service).addProjet(item);
    }

    @Test
    void updateProjetShouldDelegateToService() {
        Projet item = mock(Projet.class);
        when(service.updateProjet(item)).thenReturn(item);

        assertSame(item, controller.updateProjet(item));
        verify(service).updateProjet(item);
    }

    @Test
    void deleteShouldDelegateToService() {
        controller.deleteProjet(1L);
        verify(service).deleteProjet(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        Projet item = mock(Projet.class);
        when(service.getProjetById(1L)).thenReturn(item);

        assertSame(item, controller.getProjetById(1L));
        verify(service).getProjetById(1L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<Projet> items =
            List.of(mock(Projet.class));

        when(service.getAllProjets()).thenReturn(items);

        assertSame(items, controller.getAllProjets());
        verify(service).getAllProjets();
    }
}
