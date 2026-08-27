# Projet Spring Boot – Gestion des produits

## 📌 Présentation

Ce projet est une application **Spring Boot** de gestion de produits.  
Il expose une **API REST CRUD** permettant de créer, consulter, modifier et supprimer des produits.

Le projet utilise **PostgreSQL** pour la persistance des données, **JPA/Hibernate** pour l'accès à la base de données, **MapStruct** pour le mapping Entity/DTO, **Swagger/OpenAPI** pour la documentation des API et **Flyway** pour la gestion des migrations de la base de données.

---

## 🎯 Objectifs

- Mettre en place une architecture Spring Boot en couches.
- Développer un CRUD complet sur les produits.
- Exposer les fonctionnalités sous forme d'API REST.
- Valider les données reçues.
- Gérer les erreurs et exceptions.
- Documenter les API avec Swagger/OpenAPI.
- Versionner les modifications de la base avec Flyway.
- Utiliser PostgreSQL comme base de données.

---

## 🏗️ Architecture du projet

```text
src/
└── main/
    ├── java/
    │   └── diti/
    │       ├── config/
    │       │   └── AppConfig.java
    │       ├── controller/
    │       │   └── ProduitController.java
    │       ├── dto/
    │       │   └── ProduitDTO.java
    │       ├── entity/
    │       │   └── Produit.java
    │       ├── exception/
    │       │   ├── GlobalExceptionHandler.java
    │       │   └── ProductNotFoundException.java
    │       ├── mapper/
    │       │   └── ProduitMapper.java
    │       ├── repository/
    │       │   └── ProductRepository.java
    │       ├── REST/
    │       │   └── ProduitRestController.java
    │       ├── service/
    │       │   ├── ProductService.java
    │       │   └── impl/
    │       │       └── ProductServiceImpl.java
    │       └── DitiApplication.java
    │
    └── resources/
        ├── application.properties
        └── db/
            └── migration/
```

### Rôle des différentes couches

| Couche | Rôle |
|---|---|
| `Entity` | Représente les données stockées en base |
| `DTO` | Transporte les données de l'API |
| `Mapper` | Convertit Entity ↔ DTO |
| `Repository` | Accès à PostgreSQL avec Spring Data JPA |
| `Service` | Contient la logique métier |
| `REST Controller` | Expose les endpoints HTTP |
| `Exception` | Centralise la gestion des erreurs |
| `Flyway` | Gère les migrations de la base |
| `Swagger` | Documente et permet de tester l'API |

---

## 🛠️ Technologies utilisées

- **Java 17**
- **Spring Boot 3.2.3**
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Jakarta Validation
- MapStruct 1.5.5
- Swagger / OpenAPI
- Flyway
- Maven

---

## 🗄️ Base de données

La base utilisée est PostgreSQL.

Exemple de configuration dans `application.properties` :

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/diti4_spring_boot
spring.datasource.username=postgres
spring.datasource.password=VOTRE_MOT_DE_PASSE

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
```

> Remplacer `VOTRE_MOT_DE_PASSE` par le mot de passe PostgreSQL local.  
> Ne pas publier de mot de passe réel sur GitHub.

La table principale est :

```text
products
```

avec notamment :

```text
id
libelle
prix
description
```

---

## 🔢 Génération automatique de l'ID

L'identifiant du produit est généré automatiquement par la base grâce à :

```java
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
```

Lors de la création d'un produit, il n'est donc pas nécessaire d'envoyer `id`.

Exemple :

```json
{
  "libelle": "Ordinateur",
  "prix": 500000,
  "description": "Ordinateur portable"
}
```

La base génère automatiquement l'identifiant.

---

# 🔄 CRUD – API REST

L'API principale est :

```text
http://localhost:8080/api/produits
```

## 1. Lister tous les produits

### GET

```text
GET http://localhost:8080/api/produits
```

Réponse :

```json
[
  {
    "id": 1,
    "libelle": "Ordinateur",
    "prix": 500000,
    "description": "Ordinateur portable"
  }
]
```

---

## 2. Créer un produit

### POST

```text
POST http://localhost:8080/api/produits
```

Body JSON :

```json
{
  "libelle": "Clavier mécanique",
  "prix": 25000,
  "description": "Clavier pour ordinateur"
}
```

Réponse attendue :

```text
201 Created
```

L'ID est généré automatiquement.

---

## 3. Rechercher un produit par ID

### GET

```text
GET http://localhost:8080/api/produits/1
```

Si le produit existe :

```text
200 OK
```

Si le produit n'existe pas :

```text
404 Not Found
```

---

## 4. Modifier un produit

### PUT

```text
PUT http://localhost:8080/api/produits/1
```

Body JSON :

```json
{
  "libelle": "Clavier mécanique RGB",
  "prix": 30000,
  "description": "Clavier mécanique RGB"
}
```

Réponse :

```text
200 OK
```

---

## 5. Supprimer un produit

### DELETE

```text
DELETE http://localhost:8080/api/produits/1
```

Réponse :

```text
200 OK
```

Message :

```text
Produit supprimé avec succès
```

---

# 📚 Documentation Swagger / OpenAPI

Swagger permet de consulter et tester directement les endpoints.

### Interface Swagger UI

```text
http://localhost:8080/swagger-ui/index.html
```

### Documentation OpenAPI JSON

```text
http://localhost:8080/v3/api-docs
```

Les annotations utilisées dans le contrôleur permettent notamment de documenter :

- le groupe d'API avec `@Tag`
- les opérations avec `@Operation`
- les réponses avec `@ApiResponse`
- les réponses multiples avec `@ApiResponses`
- les champs DTO avec `@Schema`

---

# ⚠️ Gestion des erreurs

La classe :

```text
GlobalExceptionHandler
```

utilise :

```java
@RestControllerAdvice
```

pour centraliser la gestion des exceptions.

## 400 – Bad Request

Ce code est retourné lorsqu'une donnée envoyée est invalide.

Exemple :

```json
{
  "libelle": "",
  "prix": -10
}
```

La validation utilise notamment :

```java
@NotBlank
@Positive
```

---

## 404 – Not Found

Lorsqu'un produit n'existe pas :

```text
GET /api/produits/999
```

L'application déclenche :

```java
ProductNotFoundException
```

Exemple de message :

```text
Le produit avec l'id 999 n'existe pas.
```

---

## 500 – Internal Server Error

Le `GlobalExceptionHandler` prévoit également la gestion des erreurs inattendues.

---

# 🛫 Migration de la base avec Flyway

Flyway permet de versionner les modifications de la base de données.

Les scripts de migration sont placés dans :

```text
src/main/resources/db/migration/
```

Exemples de noms :

```text
V1__initialisation.sql
V2__ajout_description.sql
```

Une fois exécutée, une migration est enregistrée dans :

```text
flyway_schema_history
```

Dans ce projet, une **baseline** a été réalisée sur la base existante et la **migration V2** est visible dans l'historique Flyway.

Pour vérifier l'historique :

```sql
SELECT version, description, success
FROM flyway_schema_history
ORDER BY installed_rank;
```

Pour vérifier les produits :

```sql
SELECT * FROM products;
```

---

# 🧪 Tests avec Postman

Les endpoints peuvent être testés avec Postman.

### GET – Tous les produits

```text
http://localhost:8080/api/produits
```

### POST – Créer

```text
http://localhost:8080/api/produits
```

### GET – Par ID

```text
http://localhost:8080/api/produits/1
```

### PUT – Modifier

```text
http://localhost:8080/api/produits/1
```

### DELETE – Supprimer

```text
http://localhost:8080/api/produits/1
```

Pour POST et PUT, sélectionner :

```text
Body → raw → JSON
```

---

# ▶️ Lancer le projet

Avec Maven :

```bash
mvn spring-boot:run
```

Ou avec le Maven Wrapper :

### Windows

```bash
mvnw.cmd spring-boot:run
```

L'application démarre normalement sur :

```text
http://localhost:8080
```

---

# 📌 Résumé du fonctionnement

```text
Postman / Swagger
       │
       ▼
ProduitRestController
       │
       ▼
ProductService
       │
       ▼
ProductServiceImpl
       │
       ▼
ProductRepository
       │
       ▼
PostgreSQL
       │
       ▼
products
```

Le mapping des données est assuré par :

```text
ProduitDTO ↔ ProduitMapper ↔ Produit
```

La gestion des erreurs est assurée par :

```text
GlobalExceptionHandler
ProductNotFoundException
```

La gestion des migrations est assurée par :

```text
Flyway
```

---

# ✅ Fonctionnalités réalisées

- [x] Migration vers Spring Boot
- [x] Architecture en couches
- [x] Entité `Produit`
- [x] DTO `ProduitDTO`
- [x] Mapper MapStruct
- [x] Repository Spring Data JPA
- [x] Service métier
- [x] CRUD complet
- [x] Génération automatique de l'ID
- [x] Validation des données
- [x] Gestion des exceptions
- [x] API REST
- [x] Swagger/OpenAPI
- [x] PostgreSQL
- [x] Flyway
- [x] Baseline de la base existante
- [x] Migration V2
- [x] Tests avec Postman

---

## 👩‍💻 Projet

**Projet Spring Boot – Gestion des produits**

Branche de développement :

```text
devspring
```

Repository GitHub :

```text
https://github.com/dieyna73/examen-spring-dieynaba-sow
```

