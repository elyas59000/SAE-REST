# WasteType

#### GET /ecodrop/waste-types/

- Succés: `200` Liste de 'déchets' renvoyé avec succés

#### GET /ecodrop/waste-types/{id}

- Succés: `200` Le déchets a été trouvé et renvoyé
- Erreurs:
    - `400` L'ID founi dans l'URL n'est pas un nombre
    - `404` L'ID est un nombre valide mais il n'existe pas dans la base de données

 
#### POST /ecodrop/waste-types/

- Succés: `201` Le déchets a été enregistré avec succès (renvoie l'objet avec son nouvel ID)
- Erreurs:
    - `400` Le JSON/XML envoyé est mal formaté ou illisible.

#### PUT /ecodrop/waste-types/{id}

- Succés: `200` La modification a été appliquée.
- Erreurs:
    - `400` ID invalide, ou JSON/XML mal formaté
    - `404` Le déchet à modifier n'existe pas.  

#### DELETE /ecodrop/waste-types/{id} 

- Succés: `204` Suppression réussie.
- Erreurs:
    - `400` Format de l'URL incorrect ou ID manquant.
    - `404` Le déchet à supprimé n'existe pas
    - `409` Le déchet ne peut pas être supprimé car il est déjà lié à un point de collecte dans la table `accepts`

# CollectionPoint

#### GET /points

- Succés: `200` Liste de 'Point' renvoyé avec succés

#### GET /points/{id}

- Succés: `200` Le point a été trouvé.
- Erreurs:
    - `400` L'ID n'est pas un chiffre
    - `404` Le point de collecte n'existe pas. 

#### PUT /points/{id}

- Succés: `200` Remplacement réussi
- Erreurs:
    - `400` ID invalide ou JSON/XML mal fomaté
    - `404` Le point de collecte n'existe pas.

#### PATCH /points/{id}

- Succés: `200` Mise a jour partielle résussi
- Erreurs:
    - `400` ID invalide ou JSON/XML mal fomaté
    - `404` Le point de collecte n'existe pas.

#### DELETE/points/{id}/clear


