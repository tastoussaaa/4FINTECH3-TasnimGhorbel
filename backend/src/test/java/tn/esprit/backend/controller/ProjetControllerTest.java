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

class ProjetControllerTest {

    private final IProjetService service =
        mock(IProjetService.class);

    private final ProjetController controller =
        new ProjetController(service);

    @Test
    void addProjetShouldDelegateToService() {
        ProjetDTO dto = new ProjetDTO(99L, "Digital Banking");

        when(service.addProjet(any(Projet.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Projet result = controller.addProjet(dto);

        ArgumentCaptor<Projet> captor =
            ArgumentCaptor.forClass(Projet.class);

        verify(service).addProjet(captor.capture());

        Projet entity = captor.getValue();

        assertSame(entity, result);
        assertNull(entity.getId());
        assertEquals("Digital Banking", entity.getSujet());
    }

    @Test
    void updateProjetShouldDelegateToService() {
        ProjetDTO dto = new ProjetDTO(1L, "Digital Banking");

        Projet entity = new Projet();
        entity.setId(1L);

        when(service.getProjetById(1L)).thenReturn(entity);
        when(service.updateProjet(entity)).thenReturn(entity);

        assertSame(entity, controller.updateProjet(dto));

        assertEquals(1L, entity.getId());
        assertEquals("Digital Banking", entity.getSujet());

        verify(service).updateProjet(entity);
    }

    @Test
    void updateWithoutIdShouldBeRejected() {
        ProjetDTO dto = new ProjetDTO(null, "Digital Banking");

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateProjet(dto)
        );

        assertEquals(400, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void updateUnknownEntityShouldBeRejected() {
        ProjetDTO dto = new ProjetDTO(99L, "Digital Banking");

        when(service.getProjetById(99L)).thenReturn(null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateProjet(dto)
        );

        assertEquals(404, exception.getStatusCode().value());
        verify(service, never()).updateProjet(any());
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
