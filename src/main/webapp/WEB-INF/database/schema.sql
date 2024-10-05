CREATE TABLE IF NOT EXISTS Item (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    description TEXT,
    price REAL NOT NULL,
    stock INTEGER NOT NULL
);

CREATE TABLE IF NOT EXISTS User (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password_hash TEXT NOT NULL,
    role TEXT CHECK(role IN ('ADMIN', 'CUSTOMER', 'STOREMAN')) NOT NULL
);

    CREATE TABLE IF NOT EXISTS PurchaseOrder (
    order_id INTEGER PRIMARY KEY AUTOINCREMENT,
    user_id INTEGER,
    total_price REAL,
    FOREIGN KEY (user_id) REFERENCES User(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS OrderItem (
    order_id INTEGER,
    item_id INTEGER,
    item_name TEXT,
    quantity INTEGER NOT NULL CHECK(quantity > 0),
    FOREIGN KEY (order_id) REFERENCES PurchaseOrder(order_id) ON DELETE CASCADE,
    FOREIGN KEY (item_id) REFERENCES Item(id) ON DELETE CASCADE,
    PRIMARY KEY (order_id, item_id)
);

INSERT OR IGNORE INTO User (username, password_hash, role)
VALUES ('alice', '$2a$10$zqr96XhE9UuR/yO.PrpUV.W6qCxc7ERuOzQ/jAESGdA6Jb3ZTOm0G', 'ADMIN');
INSERT OR IGNORE INTO User (username, password_hash, role)
VALUES ('bob', '$2a$10$zqr96XhE9UuR/yO.PrpUV.W6qCxc7ERuOzQ/jAESGdA6Jb3ZTOm0G', 'STOREMAN');
INSERT OR IGNORE INTO User (username, password_hash, role)
VALUES ('charles', '$2a$10$zqr96XhE9UuR/yO.PrpUV.W6qCxc7ERuOzQ/jAESGdA6Jb3ZTOm0G', 'CUSTOMER');
INSERT OR IGNORE INTO User (username, password_hash, role)
VALUES ('david', '$2a$10$zqr96XhE9UuR/yO.PrpUV.W6qCxc7ERuOzQ/jAESGdA6Jb3ZTOm0G', 'ADMIN');
INSERT OR IGNORE INTO User (username, password_hash, role)
VALUES ('elijah', '$2a$10$zqr96XhE9UuR/yO.PrpUV.W6qCxc7ERuOzQ/jAESGdA6Jb3ZTOm0G', 'CUSTOMER');

