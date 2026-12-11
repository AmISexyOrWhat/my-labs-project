package com.vladislav.labs.repository;

import com.vladislav.labs.model.Planet;
import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PlanetRepositoryImpl implements PlanetRepository {
    private final HikariDataSource dataSource;

    public PlanetRepositoryImpl() {
        String url = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5433/lab2_db?currentSchema=planet_schema");
        String user = System.getenv().getOrDefault("DB_USER", "user");
        String pass = System.getenv().getOrDefault("DB_PASS", "password");

        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(url);
        config.setUsername(user);
        config.setPassword(pass);
        config.setMaximumPoolSize(10);
        this.dataSource = new HikariDataSource(config);
    }

    @Override
    public int save(Planet planet) {
        String sql = "INSERT INTO planet (name, diameter) VALUES (?, ?) RETURNING id";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, planet.getName());
            ps.setInt(2, planet.getDiameter());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("id");
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при сохранении планеты: " + planet);
            throw new DatabaseException("Не удалось сохранить планету", e);
        }
        return -1;
    }

    @Override
    public Planet findById(int id) {
        String sql = "SELECT * FROM planet WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Planet(rs.getInt("id"), rs.getString("name"), rs.getInt("diameter"));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка поиска по id=" + id);
            throw new DatabaseException("Не удалось найти планету по id", e);
        }
        return null;
    }

    @Override
    public Planet findByName(String name) {
        String sql = "SELECT * FROM planet WHERE name = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return new Planet(rs.getInt("id"), rs.getString("name"), rs.getInt("diameter"));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка поиска по name=" + name);
            throw new DatabaseException("Не удалось найти планету по имени", e);
        }
        return null;
    }

    @Override
    public List<Planet> findAll() {
        List<Planet> planets = new ArrayList<>();
        String sql = "SELECT * FROM planet ORDER BY id";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                planets.add(new Planet(rs.getInt("id"), rs.getString("name"), rs.getInt("diameter")));
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при получении списка планет");
            throw new DatabaseException("Не удалось получить список планет", e);
        }
        return planets;
    }

    @Override
    public boolean update(Planet planet) {
        String sql = "UPDATE planet SET name = ?, diameter = ? WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, planet.getName());
            ps.setInt(2, planet.getDiameter());
            ps.setInt(3, planet.getId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Ошибка при обновлении планеты: " + planet);
            throw new DatabaseException("Не удалось обновить планету", e);
        }
    }

    @Override
    public void deleteById(int id) {
        String sql = "DELETE FROM planet WHERE id = ?";
        try (Connection conn = dataSource.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Ошибка при удалении планеты id=" + id);
            throw new DatabaseException("Не удалось удалить планету", e);
        }
    }
}