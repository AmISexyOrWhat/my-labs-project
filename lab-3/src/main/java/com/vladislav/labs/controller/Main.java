package com.vladislav.labs.controller;

import com.vladislav.labs.model.Planet;
import com.vladislav.labs.repository.PlanetRepository;
import com.vladislav.labs.repository.PlanetRepositoryImpl;
import com.vladislav.labs.service.PlanetNotFoundException;
import com.vladislav.labs.service.PlanetService;
import com.vladislav.labs.service.PlanetServiceImpl;
import io.javalin.Javalin;
import org.flywaydb.core.Flyway;

public class Main {
    public static void main(String[] args) {

        String dbUrl = System.getenv().getOrDefault("DB_URL", "jdbc:postgresql://localhost:5433/lab2_db");
        String dbUser = System.getenv().getOrDefault("DB_USER", "user");
        String dbPass = System.getenv().getOrDefault("DB_PASS", "password");

        Flyway flyway = Flyway.configure()
                .dataSource(dbUrl, dbUser, dbPass)
                .schemas("planet_schema")
                .locations("classpath:db/migration")
                .load();
        flyway.migrate();


        PlanetRepository repository = new PlanetRepositoryImpl();
        PlanetService service = new PlanetServiceImpl(repository);


        Javalin app = Javalin.create().start(8080);


        app.get("/planets", ctx -> {
            ctx.json(service.findAll());
        });


        app.get("/planets/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            ctx.json(service.findById(id));
        });


        app.post("/planets", ctx -> {
            Planet planet = ctx.bodyAsClass(Planet.class);
            int id = service.save(planet.getName(), planet.getDiameter());
            ctx.status(201).json(new Planet(id, planet.getName(), planet.getDiameter()));
        });


        app.put("/planets/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            Planet planet = ctx.bodyAsClass(Planet.class);
            planet.setId(id);
            service.update(planet);
            ctx.status(200).result("Обновлено");
        });


        app.delete("/planets/{id}", ctx -> {
            int id = Integer.parseInt(ctx.pathParam("id"));
            service.deleteById(id);
            ctx.status(200).result("Удалено");
        });


        app.exception(PlanetNotFoundException.class, (e, ctx) -> {
            ctx.status(404).json(new ErrorResponse(e.getMessage()));
        });
        app.exception(IllegalArgumentException.class, (e, ctx) -> {
            ctx.status(400).json(new ErrorResponse(e.getMessage()));
        });

        System.out.println("Сервер запущен на http://localhost:8080");
    }


    record ErrorResponse(String message) {}
}