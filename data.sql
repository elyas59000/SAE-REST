INSERT INTO WasteType(nom,pointsPerKilo) Values('bouteille',1);
INSERT INTO WasteType(nom,pointsPerKilo) Values('plastique',5);
INSERT INTO WasteType(nom,pointsPerKilo) Values('non-recyclable',1);
INSERT INTO WasteType(nom,pointsPerKilo) Values('détritus',3);
INSERT INTO WasteType(nom,pointsPerKilo) Values('pile usagé',30);

INSERT INTO CollectionPoint(adresse,capaciteMax) Values('30 rue charle de gaulle',1);
INSERT INTO CollectionPoint(adresse,capaciteMax) Values('18 rue de l arbrisseau',5);
INSERT INTO CollectionPoint(adresse,capaciteMax) Values('2 rue deliot',3);

INSERT INTO accepts(pointid,wastetypeid) Values(1,50);
INSERT INTO accepts(pointid,wastetypeid) Values(2,500);
INSERT INTO accepts(pointid,wastetypeid) Values(3,150);
