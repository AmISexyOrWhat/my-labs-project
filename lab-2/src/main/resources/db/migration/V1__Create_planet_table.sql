CREATE TABLE IF NOT EXISTS planet_schema.planet (
                                                    id SERIAL PRIMARY KEY,
                                                    name VARCHAR(255) NOT NULL,
    diameter INTEGER NOT NULL
    );