package com.vladislav.labs.service;

import com.vladislav.labs.model.Planet;
import com.vladislav.labs.repository.PlanetRepository;

import java.util.List;

public class PlanetServiceImpl implements PlanetService {
    private final PlanetRepository repository;

    public PlanetServiceImpl(PlanetRepository repository) {
        this.repository = repository;
    }

    @Override
    public int save(String name, int diameter) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя планеты не может быть пустым");
        }
        Planet planet = new Planet(null, name, diameter);
        return repository.save(planet);
    }

    @Override
    public Planet findById(int id) {
        Planet planet = repository.findById(id);
        if (planet == null) {
            throw new PlanetNotFoundException("Планета с id=" + id + " не найдена");
        }
        return planet;
    }

    @Override
    public Planet findByName(String name) {
        Planet planet = repository.findByName(name);
        if (planet == null) {
            throw new PlanetNotFoundException("Планета с именем '" + name + "' не найдена");
        }
        return planet;
    }

    @Override
    public List<Planet> findAll() {
        return repository.findAll();
    }

    @Override
    public void update(Planet planet) {
        boolean updated = repository.update(planet);
        if (!updated) {
            throw new PlanetNotFoundException("Не удалось обновить: планета с id=" + planet.getId() + " не найдена");
        }
    }

    @Override
    public void deleteById(int id) {

        findById(id);
        repository.deleteById(id);
    }
}