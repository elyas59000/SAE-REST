Drop table if exists accepts, CollectionPoint, WasteType;

Create table WasteType(id serial primary key, nom text, pointsPerKilo int);

Create table CollectionPoint(id serial primary key, adresse text, capaciteMax int);

Create table accepts(
    pointid int,
    wastetypeid int,
    CONSTRAINT fk_pid FOREIGN KEY (pointid) REFERENCES CollectionPoint(id),
    CONSTRAINT fk_wid FOREIGN KEY (wastetypeid) REFERENCES WasteType(id),
    CONSTRAINT pk_accepts PRIMARY KEY (pointid, wastetypeid)
);