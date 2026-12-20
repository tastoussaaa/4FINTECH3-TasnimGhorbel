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

class ProjetDetailleControllerTest {

    private final IProjetDetailleService service =
        mock(IProjetDetailleService.class);

    private final IProjetService relatedService =
        mock(IProjetService.class);

    private final ProjetDetailleController controller =
        new ProjetDetailleController(relatedService, service);

    @Test
    void addProjetDetailleShouldDelegateToService() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(99L, "Application bancaire", "Spring Boot", 5000.0, java.time.LocalDate.of(2026, 12, 20), null);

        when(service.addProjetDetaille(any(ProjetDetaille.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDetaille result = controller.addProjetDetaille(dto);

        ArgumentCaptor<ProjetDetaille> captor =
            ArgumentCaptor.forClass(ProjetDetaille.class);

        verify(service).addProjetDetaille(captor.capture());

        ProjetDetaille entity = captor.getValue();

        assertSame(entity, result);
        assertNull(entity.getId());
        assertEquals("Application bancaire", entity.getDescription());
        assertEquals("Spring Boot", entity.getTechnologie());
        assertEquals(5000.0, entity.getCoutProvisoire());
        assertEquals(java.time.LocalDate.of(2026, 12, 20), entity.getDateDebut());
    }

    @Test
    void updateProjetDetailleShouldDelegateToService() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(1L, "Application bancaire", "Spring Boot", 5000.0, java.time.LocalDate.of(2026, 12, 20), null);

        ProjetDetaille entity = new ProjetDetaille();
        entity.setId(1L);

        when(service.getProjetDetailleById(1L)).thenReturn(entity);
        when(service.updateProjetDetaille(entity)).thenReturn(entity);

        assertSame(entity, controller.updateProjetDetaille(dto));

        assertEquals(1L, entity.getId());
        assertEquals("Application bancaire", entity.getDescription());
        assertEquals("Spring Boot", entity.getTechnologie());
        assertEquals(5000.0, entity.getCoutProvisoire());
        assertEquals(java.time.LocalDate.of(2026, 12, 20), entity.getDateDebut());

        verify(service).updateProjetDetaille(entity);
    }

    @Test
    void updateWithoutIdShouldBeRejected() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(null, "Application bancaire", "Spring Boot", 5000.0, java.time.LocalDate.of(2026, 12, 20), null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateProjetDetaille(dto)
        );

        assertEquals(400, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void updateUnknownEntityShouldBeRejected() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(99L, "Application bancaire", "Spring Boot", 5000.0, java.time.LocalDate.of(2026, 12, 20), null);

        when(service.getProjetDetailleById(99L)).thenReturn(null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateProjetDetaille(dto)
        );

        assertEquals(404, exception.getStatusCode().value());
        verify(service, never()).updateProjetDetaille(any());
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

    @Test
    void addWithValidRelation() {
        Projet reference = new Projet();
        reference.setId(2L);

        when(relatedService.getProjetById(2L))
            .thenReturn(reference);

        when(service.addProjetDetaille(any(ProjetDetaille.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        ProjetDetailleDTO dto = new ProjetDetailleDTO(
            null, "Application", "Java", 5000.0, java.time.LocalDate.of(2026,12,20), new EntityReferenceDTO(2L));

        ProjetDetaille result = controller.addProjetDetaille(dto);

        assertSame(reference, result.getProjet());
        verify(relatedService).getProjetById(2L);
    }

    @Test
    void addWithMissingRelationIdShouldFail() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
            null, "Application", "Java", 5000.0, java.time.LocalDate.of(2026,12,20), new EntityReferenceDTO(null));

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.addProjetDetaille(dto));

        assertEquals(400, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void addWithUnknownRelationShouldFail() {
        ProjetDetailleDTO dto = new ProjetDetailleDTO(
            null, "Application", "Java", 5000.0, java.time.LocalDate.of(2026,12,20), new EntityReferenceDTO(99L));

        when(relatedService.getProjetById(99L))
            .thenReturn(null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.addProjetDetaille(dto));

        assertEquals(404, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void updateShouldRemoveRelation() {
        ProjetDetaille item = new ProjetDetaille();
        item.setId(1L);
        item.setProjet(new Projet());

        when(service.getProjetDetailleById(1L)).thenReturn(item);
        when(service.updateProjetDetaille(item)).thenReturn(item);

        ProjetDetailleDTO dto = new ProjetDetailleDTO(
            1L, "Application", "Java", 5000.0, java.time.LocalDate.of(2026,12,20), null);

        ProjetDetaille result = controller.updateProjetDetaille(dto);

        assertNull(result.getProjet());
        verify(service).updateProjetDetaille(item);
    }

}
