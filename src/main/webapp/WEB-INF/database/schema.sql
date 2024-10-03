-- Skapa tabellen "Item" om den inte redan finns
CREATE TABLE IF NOT EXISTS Item (
                                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                                    name TEXT NOT NULL,
                                    description TEXT,
                                    price REAL NOT NULL,
                                    stock INTEGER NOT NULL
);

-- Skapa tabellen "User" om den inte redan finns
CREATE TABLE IF NOT EXISTS User (
                                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                                    username TEXT NOT NULL UNIQUE,
                                    password_hash TEXT NOT NULL,
                                    role TEXT CHECK(role IN ('ADMIN', 'CUSTOMER', 'STOREMAN')) NOT NULL
    );

-- Infoga en testanvändare
INSERT OR IGNORE INTO User (username, password_hash, role)
VALUES ('alice', '$2a$10$zqr96XhE9UuR/yO.PrpUV.W6qCxc7ERuOzQ/jAESGdA6Jb3ZTOm0G', 'ADMIN');
