-- Disable foreign key checks temporarily
SET FOREIGN_KEY_CHECKS = 0;

-- Delete existing data (in reverse order of foreign key dependencies)
DELETE FROM article_commande;
DELETE FROM commande;
DELETE FROM article;

-- Reset auto-increment counters
ALTER TABLE article_commande AUTO_INCREMENT = 1;
ALTER TABLE commande AUTO_INCREMENT = 1;
ALTER TABLE article AUTO_INCREMENT = 1;

-- Insert sample articles
INSERT INTO article (id, nom, description, prix, quantite_en_stock, created_at, updated_at) VALUES
(1, 'Ordinateur portable', 'Ordinateur portable 15.6\" avec processeur i7', 1299.99, 10, NOW(), NOW()),
(2, 'Souris sans fil', 'Souris optique sans fil', 29.99, 50, NOW(), NOW()),
(3, 'Clavier mécanique', 'Clavier mécanique RGB', 89.99, 25, NOW(), NOW()),
(4, 'Écran 24\"', 'Écran LED 24 pouces Full HD', 199.99, 15, NOW(), NOW());

-- Insert sample orders
INSERT INTO commande (id, date_commande, statut, created_at, updated_at) VALUES
(1, NOW(), 'EN_COURS', NOW(), NOW()),
(2, DATE_SUB(NOW(), INTERVAL 1 DAY), 'LIVREE', NOW(), NOW()),
(3, DATE_SUB(NOW(), INTERVAL 2 DAY), 'ANNULEE', NOW(), NOW());

-- Insert sample order items
INSERT INTO article_commande (commande_id, article_id, quantite, prix_unitaire, created_at, updated_at) VALUES
(1, 1, 2, 1299.99, NOW(), NOW()),
(1, 2, 1, 29.99, NOW(), NOW()),
(2, 3, 1, 89.99, NOW(), NOW()),
(2, 4, 2, 199.99, NOW(), NOW());

-- Re-enable foreign key checks
SET FOREIGN_KEY_CHECKS = 1;
