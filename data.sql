-- INSERTION DES TYPES DE DECHETS
INSERT INTO WasteType(nom,pointsPerKilo) Values('bouteille vide',1);
INSERT INTO WasteType(nom,pointsPerKilo) Values('plastique',5);
INSERT INTO WasteType(nom,pointsPerKilo) Values('non-recyclable',1);
INSERT INTO WasteType(nom,pointsPerKilo) Values('détritus',3);
INSERT INTO WasteType(nom,pointsPerKilo) Values('pile usagé',30);

-- INSERTION DES POINT DE COLLECTE
-- point 1 qui prend en charge pile usagé
INSERT INTO CollectionPoint(adresse,capaciteMax) Values('30 rue charle de gaulle',50);
-- point 2 qui prend en charge bouteille vide, et plastique
INSERT INTO CollectionPoint(adresse,capaciteMax) Values('18 rue de l arbrisseau',500);
-- point 3 qui prend en charge les non-recyclable
INSERT INTO CollectionPoint(adresse,capaciteMax) Values('2 rue deliot',150);

-- ATTRIBUTION AU POINT DE COLLECTE LEUR TYPE DE DECHETS
INSERT INTO accepts(pointid,wastetypeid) Values(1,5);
INSERT INTO accepts(pointid,wastetypeid) Values(2,1);
INSERT INTO accepts(pointid,wastetypeid) Values(2,2);
INSERT INTO accepts(pointid,wastetypeid) Values(3,3);

-- INSERTION UTILISATEURS
INSERT INTO users(login,password,role) Values('elyas','elyas','ADMIN');
INSERT INTO users(login,password,role) Values('test','test','USER');

-- INSRTION DEPOTS
-- elyas qui depose 25kg de pile usagé dans le depots 1 le 23 mars et qui n'a pas était collecté
INSERT INTO Deposit(userId,pointId,wasteTypeId,poids,datedepot,collecte)
Values(1,1,5,25,'2026-03-23',false);
-- test qui depose 250kg de bouteille vide dans le depots 2 le 23 mars et qui n'a pas était collecté
INSERT INTO Deposit(userId,pointId,wasteTypeId,poids,datedepot,collecte)
Values(2,2,1,250,'2026-03-23',false);
-- test qui depose 150kg de plastique dans le depots 2 le 23 mars et qui a était collecté
INSERT INTO Deposit(userId,pointId,wasteTypeId,poids,datedepot,collecte)
Values(2,2,2,150,'2026-03-23',true);

-- http -v post http://localhost:8089/ecodrop/deposits/ userId=2 pointId=3 wasteTypeId=1 poids=149 datedepot='2026-03-23' collecte=false



