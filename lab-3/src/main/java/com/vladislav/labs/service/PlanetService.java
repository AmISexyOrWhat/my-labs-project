package com.vladislav.labs.service;

import com.vladislav.labs.model.Planet;

import java.util.List;

public interface PlanetService {
    int save(String name, int diameter);
    Planet findById(int id);
    Planet findByName(String name);
    List<Planet> findAll();
    void update(Planet planet);
    void deleteById(int id);
}