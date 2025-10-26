-- sample categories (hierarchical)
INSERT INTO category (id, name, parent_id) VALUES (1, 'Electronics', NULL) ON CONFLICT DO NOTHING;
INSERT INTO category (id, name, parent_id) VALUES (2, 'Computers', 1) ON CONFLICT DO NOTHING;
INSERT INTO category (id, name, parent_id) VALUES (3, 'Laptops', 2) ON CONFLICT DO NOTHING;
INSERT INTO category (id, name, parent_id) VALUES (4, 'Phones', 1) ON CONFLICT DO NOTHING;
INSERT INTO category (id, name, parent_id) VALUES (5, 'Accessories', 1) ON CONFLICT DO NOTHING;

-- products
INSERT INTO product (id, name, price, availability_qty, category_id) VALUES
 (1, 'Ultrabook A', 999.99, 5, 3),
 (2, 'Gaming Laptop B', 1299.99, 2, 3),
 (3, 'Phone Model X', 699.99, 10, 4),
 (4, 'USB-C Charger', 19.99, 50, 5)
ON CONFLICT DO NOTHING;

-- leave cart empty initially
