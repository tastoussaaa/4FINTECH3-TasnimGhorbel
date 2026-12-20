package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProjetDetailleControllerTest {

    private final IProjetDetailleService service =
        mock(IProjetDetailleService.class);

    private final ProjetDetailleController controller =
        new ProjetDetailleController(service);

    @Test
    void addProjetDetailleShouldDelegateToService() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(service.addProjetDetaille(item)).thenReturn(item);

        assertSame(item, controller.addProjetDetaille(item));
        verify(service).addProjetDetaille(item);
    }

    @Test
    void updateProjetDetailleShouldDelegateToService() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(service.updateProjetDetaille(item)).thenReturn(item);

        assertSame(item, controller.updateProjetDetaille(item));
        verify(service).updateProjetDetaille(item);
    }

    @Test
    void deleteShouldDelegateToService() {
        controller.deleteProjetDetaille(1L);
        verify(service).deleteProjetDetaille(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(service.getProjetDetailleById(1L)).thenReturn(item);

        assertSame(item, controller.getProjetDetailleById(1L));
        verify(service).getProjetDetailleById(1L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<ProjetDetaille> items =
            List.of(mock(ProjetDetaille.class));

        when(service.getAllProjetsDetailles()).thenReturn(items);

        assertSame(items, controller.getAllProjetsDetailles());
        verify(service).getAllProjetsDetailles();
    }

    @Test
    void getDetailsByProjetShouldReturnDetails() {
        List<ProjetDetaille> items =
            List.of(mock(ProjetDetaille.class));

        when(service.getProjetDetaillesByProjet(1L)).thenReturn(items);

        assertSame(items, controller.getProjetDetaillesByProjet(1L));
        verify(service).getProjetDetaillesByProjet(1L);
    }

    @Test
    void assignDetailToProjetShouldDelegateToService() {
        ProjetDetaille item = mock(ProjetDetaille.class);
        when(service.assignProjetDetailleToProjet(1L, 2L))
            .thenReturn(item);

        assertSame(item, controller.assignProjetDetailleToProjet(1L, 2L));
        verify(service).assignProjetDetailleToProjet(1L, 2L);
    }
}
