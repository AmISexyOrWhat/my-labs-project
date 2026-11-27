package com.vladislav.labs;

import org.flywaydb.core.Flyway;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
    private static final Logger log = LoggerFactory.getLogger(Main.class);

    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5432/lab2_db", "user", "password")
                .schemas("planet_schema")

                .locations("classpath:db.migration")
                .load();
        flyway.migrate();
        log.info("Миграции выполнены, таблица planet готова.");

        PlanetRepositoryImpl repo = new PlanetRepositoryImpl();

        log.info("--- CREATE ---");
        int id = repo.save(new Planet(null, "Земля", 12742));
        log.info("Создана планета с ID: {}", id);

        log.info("--- READ (findById) ---");
        log.info("{}", repo.findById(id));

        log.info("--- READ (findByName) ---");
        log.info("{}", repo.findByName("Земля"));

        log.info("--- UPDATE ---");
        log.info("Успешно обновлено: {}", repo.update(new Planet(id, "Земля (Новая)", 12750)));

        log.info("--- FIND ALL ---");
        repo.findAll().forEach(p -> log.info("{}", p));

        log.info("--- DELETE ---");
        repo.deleteById(id);
        log.info("Удалено. Осталось планет: {}", repo.findAll().size());
    }
}