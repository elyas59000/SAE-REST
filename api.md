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
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).


#### PUT /ecodrop/waste-types/{id}

- Succés: `200` La modification a été appliquée.
- Erreurs:
    - `400` ID invalide, ou JSON/XML mal formaté
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `404` Le déchet à modifier n'existe pas.  

#### DELETE /ecodrop/waste-types/{id} 

- Succés: `204` Suppression réussie.
- Erreurs:
    - `400` Format de l'URL incorrect ou ID manquant.
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `403` : L'utilisateur n'est pas ADMIN.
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

#### GET /points/{id}/status

- Succés: `200` Renvoie l'identifiant, l'adresse, le taux de remplissage en pourcentage et le statut de saturation (`full`).
- Erreurs:
    - `400` L'ID n'est pas un chiffre.
    - `404` Le point de collecte n'existe pas.

#### GET /points/overloaded

- Succés: `200` Renvoie la liste de tous les points de collecte dont le taux d'occupation est strictement supérieur à 80%.
- Erreurs:
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `403` : L'utilisateur n'est pas admin
    - `404` url incorrecte 

#### PUT /points/{id}

- Succés: `200` Remplacement réussi
- Erreurs:
    - `400` ID invalide ou JSON/XML mal fomaté
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `404` Le point de collecte n'existe pas.

#### PATCH /points/{id}

- Succés: `200` Mise a jour partielle résussi
- Erreurs:
    - `400` ID invalide ou JSON/XML mal fomaté
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `404` Le point de collecte n'existe pas.

#### DELETE/points/{id}/clear

- Succés: `204` vidage réussi (collecte a true remplissage a 0.0 et n'impactant pas le score utilisateur) 
- Erreurs:
    - `400` ID invalide
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `403` : L'utilisateur n'est pas ADMIN.
    - `404` lien incorrecte ou point qui n'existe pas 
    - `409` Exception


---

# Users

#### GET /users/leaderboard

- Succés: `200` Renvoie la liste des 10 meilleurs recycleurs classés par score décroissant (score = poids × pointsPerKilo).
- Erreurs:
    - `404` url incorrecte 

#### PUT /users/{id}

- Succés: `200` Remplacement complet des informations de l'utilisateur réussi.
- Erreurs:
    - `400` ID invalide ou JSON/XML mal formaté.
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `404` L'utilisateur à modifier n'existe pas.

#### PATCH /users/{id}

- Succés: `200` Mise à jour partielle réussie (seuls les champs envoyés sont modifiés).
- Erreurs:
    - `400` ID invalide ou JSON/XML mal formaté.
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).

    - `404` L'utilisateur à modifier n'existe pas.

---

# Deposits

#### GET /deposits

- Succés: `200` Renvoie un résumé de tous les dépôts (uniquement le nom du déchet et l'adresse du point de collecte).

#### GET /deposits/{id}

- Succés: `200` Renvoie tous les détails d'un dépôt spécifique.
- Erreurs:
    - `400` L'ID n'est pas un chiffre.
    - `404` Le dépôt n'existe pas.

#### POST /deposits

- Succés: `201` Le dépôt a été enregistré avec succès (renvoie l'objet avec son nouvel ID).
- Erreurs:
    - `400` Le JSON/XML est mal formaté ou le poids du dépôt renseigné est négatif.
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `403` Opération refusée (Forbidden) : L'ajout de ce dépôt dépasserait la capacité maximale du point de collecte (saturation).

#### PUT /deposits/{id}

- Succés: `200` Remplacement complet du dépôt réussi.
- Erreurs:
    - `400` ID invalide ou JSON/XML mal formaté.
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `404` Le dépôt n'existe pas.

#### PATCH /deposits/{id}

- Succés: `200` Mise à jour partielle du dépôt réussie (ex: passer le statut `collecte` à true).
- Erreurs:
    - `400` ID invalide ou JSON/XML mal formaté.
    - `401` : L'utilisateur n'est pas authentifié (token manquant ou invalide).
    - `404` Le dépôt n'existe pas.


#### GET /auth/token
- Description : Permet de s'authentifier et de récupérer un jeton/rôle.
- Succès : `200` Renvoie le token et le rôle de l'utilisateur.
- Erreurs :
  - `401` Header d'authentification manquant ou identifiants incorrects.