package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EntrepriseControllerTest {

    private final IEntrepriseService service =
        mock(IEntrepriseService.class);

    private final EntrepriseController controller =
        new EntrepriseController(service);

    @Test
    void addEntrepriseShouldDelegateToService() {
        Entreprise item = mock(Entreprise.class);
        when(service.addEntreprise(item)).thenReturn(item);

        assertSame(item, controller.addEntreprise(item));
        verify(service).addEntreprise(item);
    }

    @Test
    void updateEntrepriseShouldDelegateToService() {
        Entreprise item = mock(Entreprise.class);
        when(service.updateEntreprise(item)).thenReturn(item);

        assertSame(item, controller.updateEntreprise(item));
        verify(service).updateEntreprise(item);
    }

    @Test
    void deleteShouldDelegateToService() {
        controller.deleteEntreprise(1L);
        verify(service).deleteEntreprise(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        Entreprise item = mock(Entreprise.class);
        when(service.getEntrepriseById(1L)).thenReturn(item);

        assertSame(item, controller.getEntrepriseById(1L));
        verify(service).getEntrepriseById(1L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<Entreprise> items =
            List.of(mock(Entreprise.class));

        when(service.getAllEntreprises()).thenReturn(items);

        assertSame(items, controller.getAllEntreprises());
        verify(service).getAllEntreprises();
    }
}
