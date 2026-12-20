package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.service.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EquipeControllerTest {

    private final IEquipeService service =
        mock(IEquipeService.class);

    private final EquipeController controller =
        new EquipeController(service);

    @Test
    void addEquipeShouldDelegateToService() {
        Equipe item = mock(Equipe.class);
        when(service.addEquipe(item)).thenReturn(item);

        assertSame(item, controller.addEquipe(item));
        verify(service).addEquipe(item);
    }

    @Test
    void updateEquipeShouldDelegateToService() {
        Equipe item = mock(Equipe.class);
        when(service.updateEquipe(item)).thenReturn(item);

        assertSame(item, controller.updateEquipe(item));
        verify(service).updateEquipe(item);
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
}
