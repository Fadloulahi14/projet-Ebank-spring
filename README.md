# Banque API Spring Boot - Architecture Clean & Sécurisée (JWT)

API Spring Boot de gestion de comptes bancaires avec PostgreSQL Neon, refactorisée selon les principes de la **Clean Architecture** et sécurisée via **JWT (JSON Web Token)**.

## 🏗 Architecture & Flux de Données

Le projet est conçu avec des responsabilités strictement séparées et un sens de dépendance à sens unique. 

### 1. Les Couches (Layers)

| Couche | Rôle | Règles Strictes |
| --- | --- | --- |
| **Controllers** (`controller`) | Points d'entrée de l'API. | Reçoivent et retournent uniquement des **DTOs**. Interagissent **uniquement** avec les `Helpers`. Aucune logique métier. |
| **Helpers** (`helper`) | Orchestrateurs et ponts. | Utilisent les `Mappers` pour convertir DTO <-> Modèles. Appellent les `Services`. Ne contiennent pas de logique métier de base. |
| **Services** (`service`) | Logique Métier (Core). | Ne manipulent **que** des entités (`Models`). Ne connaissent pas les DTOs. |
| **Repositories** (`repository`) | Accès aux données. | Interfaces `Spring Data JPA`. |
| **Models** (`model`) | Entités JPA. | Reflètent la base de données. Ne contiennent pas de DTOs. |
| **DTOs** (`dto`) | Objets de Transfert. | Transportent les données entre l'API et le Helper. |
| **Mappers** (`mapper`) | Conversion des données. | Utilisent `MapStruct` pour convertir DTOs vers Models et inversement. |
| **Wrappers** (`wrapper`) | Standardisation. | La classe `ApiResponse<T>` unifie la structure JSON retournée par tous les Controllers. |

### 2. Le Flux des Requêtes (Flow)

Voici comment une requête traverse le système :

```text
CLIENT HTTP -> Controller -> Helper -> Mappers -> Service -> Repository -> Base de données (PostgreSQL)
```
1. Le **Controller** intercepte la requête et valide le DTO.
2. Le **Controller** appelle le **Helper**.
3. Le **Helper** convertit le DTO en `Model` via le **Mapper**.
4. Le **Helper** passe le `Model` au **Service**.
5. Le **Service** effectue la logique métier (ex: vérifier le solde) et utilise le **Repository** pour sauvegarder.
6. Le **Service** retourne le `Model` sauvegardé au **Helper**.
7. Le **Helper** convertit le `Model` en DTO de réponse et le renvoie au **Controller**.
8. Le **Controller** enveloppe le tout dans un `ApiResponse` et le renvoie au client.

---

## 🔒 Sécurité (JWT - JSON Web Token)

L'API est entièrement sécurisée via Spring Security et utilise des tokens JWT stateless.

### Composants de Sécurité :
- **AppUser / Role** : Entités dédiées à la gestion des utilisateurs de l'API.
- **SecurityConfig** : Configure les endpoints publics (Swagger, Login) et sécurise le reste (`anyRequest().authenticated()`). Désactive la session (`STATELESS`).
- **JwtUtils** : Génère, valide et lit le token JWT avec une clé secrète configurée dans `application.yaml`.
- **JwtAuthenticationFilter** : Intercepte chaque requête, vérifie l'en-tête `Authorization: Bearer <token>`, le valide et charge le contexte de sécurité.
- **AuthController** : Permet de s'authentifier via `/api/auth/login` et retourne le token JWT généré.

---

## 🛠 Technologies

- Java 17
- Spring Boot 3
- Spring Security (JWT)
- Spring Data JPA
- MapStruct (Mapping DTO <-> Model performant)
- PostgreSQL (Neon)
- SpringDoc OpenAPI / Swagger UI

---

## 🚀 Lancement & Configuration

La configuration principale se trouve dans `src/main/resources/application.yaml`.
**Renseignez ou vérifiez vos clés secrètes JWT (`app.jwt-secret`) et votre base de données.**

```bash
# Compilation (génère les classes MapStruct)
./mvnw clean compile

# Lancement
./mvnw spring-boot:run
```

Une fois démarrée :
- **API** : `http://localhost:8081`
- **Swagger UI** : `http://localhost:8081/swagger-ui` (Interface Swagger pour tester)
- **OpenAPI JSON** : `http://localhost:8081/api-docs`

---

## 📡 Endpoints Principaux

*Rappel : Presque tous les endpoints nécessitent un Header `Authorization: Bearer <votre_token>`.*

### Authentification (Public)
- `POST /api/auth/login` : Connecte un utilisateur existant et renvoie le token JWT.

### Gestion des Comptes
*Tous ces endpoints retournent une structure unifiée type `ApiResponse<T>` (`success`, `message`, `data`).*

- `POST /api/comptes` : Créer un compte.
- `GET /api/comptes/client/{clientId}` : Lister les comptes d'un client.
- `GET /api/comptes/numero/{numero}` : Trouver un compte par son numéro unique.
- `GET /api/comptes/{compteId}` : Obtenir les détails complets d'un compte.
- `POST /api/comptes/{compteId}/transactions` : Effectuer un dépôt ou un retrait.

---

## ✅ Règles Métier Incluses

- **Dépôt** : Montant minimum de 10 000 FCFA/Euro.
- **Retrait** : Un compte peut descendre jusqu'à un découvert autorisé de -50 000 FCFA/Euro.
- **Transactions** : Historisées de manière automatique lors d'un mouvement sur le compte.
- **Gestion des Exceptions** : Gérées globalement (ex: `InsufficientFundsException`) et converties en réponses JSON propres.


./mvnw spring-boot:run