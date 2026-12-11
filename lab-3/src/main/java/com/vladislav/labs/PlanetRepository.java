package com.vladislav.labs;

import java.util.List;

public interface PlanetRepository {
    int save(Planet planet);
    Planet findById(int id);
    Planet findByName(String name);
    List<Planet> findAll();
    boolean update(Planet planet);
    void deleteById(int id);
}