package com.vladislav.labs;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PlanetServiceImplTest {

    @Mock
    private PlanetRepository repository;

    @InjectMocks
    private com.vladislav.labs.PlanetServiceImpl service;

    @Test
    void save_ShouldReturnId() {
        Planet planet = new Planet(1, "Земля", 12742);
        when(repository.save(any(Planet.class))).thenReturn(1);


        int id = service.save("Земля", 12742);


        assertEquals(1, id);
        verify(repository).save(any(Planet.class));
    }

    @Test
    void save_EmptyName_ShouldThrowException() {

        assertThrows(IllegalArgumentException.class, () -> service.save("", 100));
        verify(repository, never()).save(any()); // Проверяем, что в БД не пошли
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


        assertThrows(com.vladislav.labs.PlanetNotFoundException.class, () -> service.findById(99));
    }

    @Test
    void update_WhenNotExists_ShouldThrowException() {

        Planet planet = new Planet(99, "Новая", 100);
        when(repository.update(planet)).thenReturn(false); // Репозиторий говорит, что не нашел


        assertThrows(com.vladislav.labs.PlanetNotFoundException.class, () -> service.update(planet));
    }

    @Test
    void deleteById_WhenNotExists_ShouldThrowException() {
        when(repository.findById(99)).thenReturn(null);


        assertThrows(com.vladislav.labs.PlanetNotFoundException.class, () -> service.deleteById(99));
    }
}