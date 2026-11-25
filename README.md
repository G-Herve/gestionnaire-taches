# Gestionnaire de tâches

Application web de gestion de tâches, sur le modèle d'un tableau Kanban.
Elle permet d'ajouter une tâche, de la déplacer entre trois colonnes
(À faire, En cours, Terminé) et de la supprimer.

![Capture d'écran du tableau Kanban](docs/kanban.png)

## Technologies

**Backend**
- Java 21
- Spring Boot 4 : API REST (Spring Web), accès aux données (Spring Data JPA), validation des requêtes
- Spring Security Crypto : hachage des mots de passe avec BCrypt

**Base de données**
- PostgreSQL 18

**Frontend**
- HTML, CSS et JavaScript (sans framework), avec `fetch` pour appeler l'API

**Outils**
- Maven : gestion des dépendances et compilation
- Git : versionnement du code
- Postman : tests de l'API
- IntelliJ IDEA et VS Code : éditeurs de code

## Architecture

Le backend est organisé en couches. Chaque couche a une seule responsabilité,
et une requête les traverse dans cet ordre :

`Client (navigateur) → Controller → Service → Repository → PostgreSQL`

La réponse fait le chemin inverse, sous forme de JSON.

| Dossier | Rôle |
|---|---|
| `controller` | Reçoit les requêtes HTTP (`GET`, `POST`, `PUT`, `PATCH`, `DELETE`), déclenche la validation et appelle le service. Il ne contient aucune logique métier. |
| `service` | Contient la logique : vérifier qu'un utilisateur existe, hacher un mot de passe, refuser un email déjà utilisé, convertir une entité en réponse. |
| `repository` | Interfaces Spring Data JPA qui lisent et écrivent en base, sans écrire de SQL à la main. |
| `model` | Entités JPA (`Utilisateur`, `Tache`) : chaque classe correspond à une table PostgreSQL. |
| `dto` | Objets échangés avec le client (`TacheRequest`, `TacheResponse`, `UtilisateurResponse`...). Ils séparent ce que l'API expose de ce qui est stocké : le mot de passe, même haché, n'est jamais renvoyé. |
| `exception` | Exceptions qui se traduisent en codes HTTP : `ResourceNotFoundException` (404) et `ConflictException` (409). |
| `config` | Configuration : CORS (autorise le frontend à appeler l'API) et encodeur BCrypt pour les mots de passe. |

### Choix de conception

- **Validation à l'entrée** : les DTO portent des contraintes (`@NotBlank`, `@Size`, `@Email`, `@Pattern`) vérifiées avant d'entrer dans le service. Une requête invalide reçoit un 400.
- **Base de données** : le schéma est écrit en SQL (`database/schema.sql`), avec une clé étrangère entre `tache` et `utilisateur` et une contrainte `CHECK` sur le statut. Hibernate est configuré en `validate` : il vérifie que les entités correspondent aux tables sans les modifier.
- **Mots de passe** : hachés avec BCrypt avant d'être enregistrés, et jamais renvoyés par l'API.
- **Frontend** : en JavaScript pur, découpé en `api.js` (appels `fetch`) et `main.js` (affichage). Les textes sont insérés avec `textContent` et non `innerHTML`, pour éviter les failles XSS.

## API

URL de base : `http://localhost:8080/api`

| Méthode | URL | Rôle | Codes de réponse |
|---|---|---|---|
| `GET` | `/taches` | Lister toutes les tâches | 200 |
| `POST` | `/taches` | Créer une tâche | 201, 400, 404 |
| `PUT` | `/taches/{id}` | Modifier le titre, la description et le propriétaire | 200, 400, 404 |
| `PATCH` | `/taches/{id}/statut` | Changer de colonne (`A_FAIRE`, `EN_COURS`, `TERMINE`) | 200, 400, 404 |
| `DELETE` | `/taches/{id}` | Supprimer une tâche | 204, 404 |
| `POST` | `/utilisateurs` | Créer un compte (mot de passe haché) | 201, 400, 409 |

Exemple : créer une tâche

```json
POST /api/taches
{
  "titre": "Rédiger la lettre de motivation",
  "description": "Candidature Polytech",
  "utilisateurId": 2
}
```

## Lancer le projet

### Prérequis

Java 21, PostgreSQL, Git, et VS Code avec l'extension Live Server (pour le frontend).

### 1. Base de données

```bash
psql -U postgres -c "CREATE DATABASE gestionnaire_taches;"
psql -U postgres -d gestionnaire_taches -f database/schema.sql
```

### 2. Backend

Le mot de passe PostgreSQL est lu dans la variable d'environnement `DB_PASSWORD` : il n'est jamais écrit dans le dépôt.

PowerShell :

```powershell
cd backend
$env:DB_PASSWORD="votre_mot_de_passe"
.\mvnw spring-boot:run
```

Invite de commandes (`cmd`) :

```bash
cd backend
set DB_PASSWORD=votre_mot_de_passe
mvnw spring-boot:run
```

L'API écoute sur `http://localhost:8080`.

### 3. Frontend

Ouvrir le dossier `frontend` dans VS Code, puis clic droit sur `index.html` → **Open with Live Server**. La page s'ouvre sur `http://127.0.0.1:5500`. Cette origine est autorisée par la configuration CORS du backend.

### 4. Créer un utilisateur de test

Le frontend crée les tâches pour l'utilisateur d'id `2`. Créer un compte avec :

```
POST http://localhost:8080/api/utilisateurs
{ "nom": "Marie", "email": "marie@exemple.com", "motDePasse": "motdepasse123" }
```

Si le compte obtient un autre `id`, modifier la valeur dans `frontend/js/main.js`.

## Limites actuelles et suite

- **Pas d'authentification** : l'identifiant de l'utilisateur est écrit en dur dans `main.js`. Prochaine étape : connexion et sécurisation des routes avec Spring Security et un jeton JWT.
- **Liste non filtrée** : `GET /taches` renvoie les tâches de tous les utilisateurs. Elle devra être limitée à l'utilisateur connecté.
- **Messages d'erreur** : le texte des exceptions n'est pas renvoyé au client, qui ne reçoit que le code HTTP.
- **Tests** : l'API a été testée à la main avec Postman. Ajouter des tests automatisés (JUnit, MockMvc).
- **Frontend** : les erreurs de l'API ne sont pas encore affichées à l'utilisateur.
