package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.backend.dto.*;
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
        EntrepriseDTO dto = new EntrepriseDTO(99L, "FinTech", "Tunis");

        when(service.addEntreprise(any(Entreprise.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Entreprise result = controller.addEntreprise(dto);

        ArgumentCaptor<Entreprise> captor =
            ArgumentCaptor.forClass(Entreprise.class);

        verify(service).addEntreprise(captor.capture());

        Entreprise entity = captor.getValue();

        assertSame(entity, result);
        assertNull(entity.getId());
        assertEquals("FinTech", entity.getNom());
        assertEquals("Tunis", entity.getAdresse());
    }

    @Test
    void updateEntrepriseShouldDelegateToService() {
        EntrepriseDTO dto = new EntrepriseDTO(1L, "FinTech", "Tunis");

        Entreprise entity = new Entreprise();
        entity.setId(1L);

        when(service.getEntrepriseById(1L)).thenReturn(entity);
        when(service.updateEntreprise(entity)).thenReturn(entity);

        assertSame(entity, controller.updateEntreprise(dto));

        assertEquals(1L, entity.getId());
        assertEquals("FinTech", entity.getNom());
        assertEquals("Tunis", entity.getAdresse());

        verify(service).updateEntreprise(entity);
    }

    @Test
    void updateWithoutIdShouldBeRejected() {
        EntrepriseDTO dto = new EntrepriseDTO(null, "FinTech", "Tunis");

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateEntreprise(dto)
        );

        assertEquals(400, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void updateUnknownEntityShouldBeRejected() {
        EntrepriseDTO dto = new EntrepriseDTO(99L, "FinTech", "Tunis");

        when(service.getEntrepriseById(99L)).thenReturn(null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateEntreprise(dto)
        );

        assertEquals(404, exception.getStatusCode().value());
        verify(service, never()).updateEntreprise(any());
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
