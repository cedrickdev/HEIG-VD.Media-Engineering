-- Création de la table Films
CREATE TABLE Createurs (
    idCreateur INT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL
);
-- Insertion des données dans Films
INSERT INTO Createurs (idCreateur, nom) VALUES
(1, 'Alice'),
(2, 'Bob'),
(3, 'Clara');

-- Création de la table Utilisateurs
CREATE TABLE Publications (
    idPub INT PRIMARY KEY,
    idCreateur INT NOT NULL,
    titre VARCHAR(10) NOT NULL,
    date DATE NOT NULL
    
);
-- Insertion des données dans Utilisateurs
INSERT INTO Publications (idPub, idCreateur, titre, date) VALUES
(101, 1, 'Sunset', '2024-06-18'),
(102, 1, 'Forest', '2024-06-19'),
(103, 2, 'Cityscape', '2024-06-20'),
(104, 3, 'Portrait', '2024-06-21');

-- Création de la table Visionnages
CREATE TABLE Abonnements (
    idCreateur INT NOT NULL,
    idAbonne INT NOT NULL
);
-- Insertion des données dans Visionnages
INSERT INTO Abonnements (idCreateur, idAbonne) VALUES
(1,2),
(2,1),
(2,3);

-- Création de la table Visionnages
CREATE TABLE Likes (
    idPub INT NOT NULL,
    idCreateur INT NOT NULL
);
-- Insertion des données dans Visionnages
INSERT INTO likes (idPub,idCreateur) VALUES
(101,2),
(102,3),
(103,1),
(104,1);
-- Affichage des tables
/* SHOW TABLES; */
SELECT * FROM Createurs;
SELECT * FROM Publications;
SELECT * FROM Abonnements;
SELECT * FROM Likes;

