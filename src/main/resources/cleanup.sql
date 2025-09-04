-- Drop foreign key constraints first
ALTER TABLE instructionspeciale DROP FOREIGN KEY IF EXISTS instructionspeciale_ibfk_1;
ALTER TABLE articlecommande DROP FOREIGN KEY IF EXISTS articlecommande_ibfk_1;

-- Drop tables in the correct order to avoid foreign key constraint violations
DROP TABLE IF EXISTS instructionspeciale;
DROP TABLE IF EXISTS articlecommande;
DROP TABLE IF EXISTS commande;
DROP TABLE IF EXISTS produit;

-- Recreate the database
DROP DATABASE IF EXISTS pfa;
CREATE DATABASE pfa;
USE pfa;
