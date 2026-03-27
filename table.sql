Drop table if exists accepts, CollectionPoint, WasteType,users, Deposit;

Create table WasteType(id serial primary key, nom text, pointsPerKilo int);

Create table CollectionPoint(id serial primary key, adresse text, capaciteMax int);

Create table accepts(
    pointid int,
    wastetypeid int,
    CONSTRAINT fk_pid FOREIGN KEY (pointid) REFERENCES CollectionPoint(id),
    CONSTRAINT fk_wid FOREIGN KEY (wastetypeid) REFERENCES WasteType(id),
    CONSTRAINT pk_accepts PRIMARY KEY (pointid, wastetypeid)
);

CREATE TABLE users(id serial primary key, login text, password text,role varchar(5));

CREATE TABLE Deposit(
    id serial,
    userId int,
    pointId int,
    wasteTypeId int,
    poids int,
    datedepot date,
    collecte boolean,
    CONSTRAINT fk_userId FOREIGN KEY (userId) REFERENCES users(id),
    CONSTRAINT fk_pointId FOREIGN KEY (pointId) REFERENCES CollectionPoint(id),
    CONSTRAINT fk_wid FOREIGN KEY (wasteTypeId) REFERENCES WasteType(id),
    CONSTRAINT chk_poids CHECK (poids >= 0)
);