package com.vladislav.labs;

import com.vladislav.labs.model.Planet;
import com.vladislav.labs.repository.PlanetRepository;
import com.vladislav.labs.service.PlanetNotFoundException;
import com.vladislav.labs.service.PlanetServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlanetServiceImplTest {

    @Mock
    private PlanetRepository repository;

    @InjectMocks
    private PlanetServiceImpl service; // <-- Импорт сверху, без полного пути

    @Test
    void save_ShouldReturnId() {
        when(repository.save(any(Planet.class))).thenReturn(1);
        int id = service.save("Земля", 12742);
        assertEquals(1, id);
        verify(repository).save(any(Planet.class));
    }

    @Test
    void save_EmptyName_ShouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> service.save("", 100));
        verify(repository, never()).save(any());
    }

    @Test
    void findById_WhenExists_ShouldReturnPlanet() {
        Planet planet = new Planet(1, "Земля", 12742);
        when(repository.findById(1)).thenReturn(planet);
        Planet found = service.findById(1);
        assertNotNull(found);
        assertEquals("Земля", found.getName());
    }

    @Test
    void findById_WhenNotExists_ShouldThrowException() {
        when(repository.findById(99)).thenReturn(null);
        assertThrows(PlanetNotFoundException.class, () -> service.findById(99));
    }

    @Test
    void findByName_WhenExists_ShouldReturnPlanet() {
        Planet planet = new Planet(1, "Земля", 12742);
        when(repository.findByName("Земля")).thenReturn(planet);
        Planet found = service.findByName("Земля");
        assertNotNull(found);
        assertEquals("Земля", found.getName());
    }

    @Test
    void findByName_WhenNotExists_ShouldThrowException() {
        when(repository.findByName("Марс")).thenReturn(null);
        assertThrows(PlanetNotFoundException.class, () -> service.findByName("Марс"));
    }

    @Test
    void findAll_ShouldReturnList() {
        Planet p1 = new Planet(1, "Земля", 12742);
        Planet p2 = new Planet(2, "Марс", 6779);
        when(repository.findAll()).thenReturn(List.of(p1, p2));
        List<Planet> result = service.findAll();
        assertEquals(2, result.size());
        verify(repository).findAll();
    }

    @Test
    void update_WhenExists_ShouldUpdate() {
        Planet planet = new Planet(1, "Земля (Новая)", 12750);
        when(repository.update(planet)).thenReturn(true);
        assertDoesNotThrow(() -> service.update(planet));
        verify(repository).update(planet);
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {
        Planet planet = new Planet(99, "Новая", 100);
        when(repository.update(planet)).thenReturn(false);
        assertThrows(PlanetNotFoundException.class, () -> service.update(planet));
    }

    @Test
    void deleteById_WhenExists_ShouldDelete() {
        Planet planet = new Planet(1, "Земля", 12742);
        when(repository.findById(1)).thenReturn(planet);
        assertDoesNotThrow(() -> service.deleteById(1));
        verify(repository).deleteById(1);
    }

    @Test
    void deleteById_WhenNotExists_ShouldThrowException() {
        when(repository.findById(99)).thenReturn(null);
        assertThrows(PlanetNotFoundException.class, () -> service.deleteById(99));
    }
}