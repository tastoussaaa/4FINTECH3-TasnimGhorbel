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

class EquipeControllerTest {

    private final IEquipeService service =
        mock(IEquipeService.class);

    private final IEntrepriseService relatedService =
        mock(IEntrepriseService.class);

    private final EquipeController controller =
        new EquipeController(relatedService, service);

    @Test
    void addEquipeShouldDelegateToService() {
        EquipeDTO dto = new EquipeDTO(99L, "Equipe Finance", "FinTech", null);

        when(service.addEquipe(any(Equipe.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        Equipe result = controller.addEquipe(dto);

        ArgumentCaptor<Equipe> captor =
            ArgumentCaptor.forClass(Equipe.class);

        verify(service).addEquipe(captor.capture());

        Equipe entity = captor.getValue();

        assertSame(entity, result);
        assertNull(entity.getId());
        assertEquals("Equipe Finance", entity.getNom());
        assertEquals("FinTech", entity.getSpecialite());
    }

    @Test
    void updateEquipeShouldDelegateToService() {
        EquipeDTO dto = new EquipeDTO(1L, "Equipe Finance", "FinTech", null);

        Equipe entity = new Equipe();
        entity.setId(1L);

        when(service.getEquipeById(1L)).thenReturn(entity);
        when(service.updateEquipe(entity)).thenReturn(entity);

        assertSame(entity, controller.updateEquipe(dto));

        assertEquals(1L, entity.getId());
        assertEquals("Equipe Finance", entity.getNom());
        assertEquals("FinTech", entity.getSpecialite());

        verify(service).updateEquipe(entity);
    }

    @Test
    void updateWithoutIdShouldBeRejected() {
        EquipeDTO dto = new EquipeDTO(null, "Equipe Finance", "FinTech", null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateEquipe(dto)
        );

        assertEquals(400, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void updateUnknownEntityShouldBeRejected() {
        EquipeDTO dto = new EquipeDTO(99L, "Equipe Finance", "FinTech", null);

        when(service.getEquipeById(99L)).thenReturn(null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.updateEquipe(dto)
        );

        assertEquals(404, exception.getStatusCode().value());
        verify(service, never()).updateEquipe(any());
    }

    @Test
    void deleteShouldDelegateToService() {
        controller.deleteEquipe(1L);
        verify(service).deleteEquipe(1L);
    }

    @Test
    void getByIdShouldReturnEntity() {
        Equipe item = mock(Equipe.class);
        when(service.getEquipeById(1L)).thenReturn(item);

        assertSame(item, controller.getEquipeById(1L));
        verify(service).getEquipeById(1L);
    }

    @Test
    void getAllShouldReturnEntities() {
        List<Equipe> items =
            List.of(mock(Equipe.class));

        when(service.getAllEquipes()).thenReturn(items);

        assertSame(items, controller.getAllEquipes());
        verify(service).getAllEquipes();
    }

    @Test
    void getEquipesByEntrepriseShouldReturnTeams() {
        List<Equipe> items = List.of(mock(Equipe.class));
        when(service.getEquipesByEntreprise(1L)).thenReturn(items);

        assertSame(items, controller.getEquipesByEntreprise(1L));
        verify(service).getEquipesByEntreprise(1L);
    }

    @Test
    void assignEquipeToEntrepriseShouldDelegateToService() {
        Equipe item = mock(Equipe.class);
        when(service.assignEquipeToEntreprise(1L, 2L)).thenReturn(item);

        assertSame(item, controller.assignEquipeToEntreprise(1L, 2L));
        verify(service).assignEquipeToEntreprise(1L, 2L);
    }

    @Test
    void assignEquipeToProjetShouldDelegateToService() {
        Equipe item = mock(Equipe.class);
        when(service.assignEquipeToProjet(1L, 2L)).thenReturn(item);

        assertSame(item, controller.assignEquipeToProjet(1L, 2L));
        verify(service).assignEquipeToProjet(1L, 2L);
    }

    @Test
    void addWithValidRelation() {
        Entreprise reference = new Entreprise();
        reference.setId(2L);

        when(relatedService.getEntrepriseById(2L))
            .thenReturn(reference);

        when(service.addEquipe(any(Equipe.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));

        EquipeDTO dto = new EquipeDTO(
            null, "Equipe Finance", "FinTech", new EntityReferenceDTO(2L));

        Equipe result = controller.addEquipe(dto);

        assertSame(reference, result.getEntreprise());
        verify(relatedService).getEntrepriseById(2L);
    }

    @Test
    void addWithMissingRelationIdShouldFail() {
        EquipeDTO dto = new EquipeDTO(
            null, "Equipe Finance", "FinTech", new EntityReferenceDTO(null));

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.addEquipe(dto));

        assertEquals(400, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void addWithUnknownRelationShouldFail() {
        EquipeDTO dto = new EquipeDTO(
            null, "Equipe Finance", "FinTech", new EntityReferenceDTO(99L));

        when(relatedService.getEntrepriseById(99L))
            .thenReturn(null);

        ResponseStatusException exception = assertThrows(
            ResponseStatusException.class,
            () -> controller.addEquipe(dto));

        assertEquals(404, exception.getStatusCode().value());
        verifyNoInteractions(service);
    }

    @Test
    void updateShouldRemoveRelation() {
        Equipe item = new Equipe();
        item.setId(1L);
        item.setEntreprise(new Entreprise());

        when(service.getEquipeById(1L)).thenReturn(item);
        when(service.updateEquipe(item)).thenReturn(item);

        EquipeDTO dto = new EquipeDTO(
            1L, "Equipe Finance", "FinTech", null);

        Equipe result = controller.updateEquipe(dto);

        assertNull(result.getEntreprise());
        verify(service).updateEquipe(item);
    }

}
