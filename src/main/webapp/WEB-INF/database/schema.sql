CREATE TABLE IF NOT EXISTS Item (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    name TEXT NOT NULL,
    description TEXT,
    category TEXT,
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
    date_column TEXT,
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

INSERT INTO Item (name, description, category, price, stock) VALUES
('Classic Watch', 'Elegant wristwatch with leather strap', 'Accessories', 150.99, 20),
('Wireless Headphones', 'Over-ear noise-cancelling headphones', 'Electronics', 299.95, 50),
('Leather Wallet', 'Genuine leather wallet with multiple compartments', 'Accessories', 45.00, 35),
('Gaming Mouse', 'Ergonomic gaming mouse with programmable buttons', 'Electronics', 59.99, 100),
('Cotton T-shirt', 'Soft cotton T-shirt available in various colors', 'Clothing', 19.99, 150),
('Sneakers', 'Comfortable running sneakers with cushioned soles', 'Footwear', 89.99, 80),
('Stainless Steel Water Bottle', 'Insulated water bottle keeps drinks cold for 24 hours', 'Accessories', 24.50, 60),
('Bluetooth Speaker', 'Portable speaker with 10 hours of battery life', 'Electronics', 129.99, 45),
('Sunglasses', 'Polarized sunglasses with UV protection', 'Accessories', 35.00, 70),
('Backpack', 'Durable backpack with multiple compartments', 'Bags', 79.99, 40),
('Laptop Stand', 'Adjustable laptop stand for ergonomic comfort', 'Office Supplies', 49.99, 30),
('Yoga Mat', 'Non-slip yoga mat with cushioning for support', 'Fitness', 39.99, 100),
('Running Shorts', 'Lightweight running shorts with breathable fabric', 'Clothing', 29.99, 120),
('Wireless Charger', 'Fast wireless charger compatible with multiple devices', 'Electronics', 49.99, 80),
('Desk Lamp', 'LED desk lamp with adjustable brightness', 'Office Supplies', 59.99, 25),
('Travel Mug', 'Stainless steel travel mug with spill-proof lid', 'Accessories', 18.99, 55),
('Sports Watch', 'Waterproof sports watch with heart rate monitor', 'Accessories', 199.99, 15),
('Wireless Keyboard', 'Compact wireless keyboard with rechargeable battery', 'Electronics', 69.99, 60),
('Cooking Set', 'Non-stick cooking set with pots and pans', 'Kitchen', 149.99, 40),
('Smart Thermostat', 'Energy-saving thermostat with remote control via app', 'Electronics', 199.00, 35);

