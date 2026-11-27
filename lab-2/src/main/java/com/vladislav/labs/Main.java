package com.vladislav.labs;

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
        System.out.println("Миграции выполнены, таблица planet готова.");

        PlanetRepositoryImpl repo = new PlanetRepositoryImpl();

        System.out.println("--- CREATE ---");
        int id = repo.save(new Planet(null, "Земля", 12742));
        System.out.println("Создана планета с ID: " + id);

        System.out.println("--- READ (findById) ---");
        System.out.println(repo.findById(id));

        System.out.println("--- READ (findByName) ---");
        System.out.println(repo.findByName("Земля"));

        System.out.println("--- UPDATE ---");
        System.out.println("Успешно обновлено: " + repo.update(new Planet(id, "Земля (Новая)", 12750)));

        System.out.println("--- FIND ALL ---");
        repo.findAll().forEach(System.out::println);

        System.out.println("--- DELETE ---");
        repo.deleteById(id);
        System.out.println("Удалено. Осталось планет: " + repo.findAll().size());
    }
}