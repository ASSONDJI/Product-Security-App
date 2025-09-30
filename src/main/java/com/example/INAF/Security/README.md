# Security - Gestion des Produits

## Description
Application Spring Boot pour la gestion des produits, avec création, lecture, mise à jour et suppression (CRUD).  
Inclut la documentation Swagger pour les endpoints REST.

## Technologies utilisées
- Java 17
- Spring Boot 3.5.6
- Spring Data JPA
- PostgreSQL
- Spring Security
- Springdoc OpenAPI (Swagger)
- Maven

## Fonctionnalités
- CRUD pour les produits
- Pagination pour la récupération des produits
- Sécurisation des endpoints avec Spring Security
- Documentation des endpoints via Swagger UI

## Installation
1. Cloner le projet :
```bash
git clone <URL_DU_PROJET>
```
2. Se déplacer dans le dossier du projet :

```
cd Security
```

3. Configurer la base de données PostgreSQL :
``` 
spring.datasource.url=jdbc:postgresql://localhost:5432/nom_de_la_base
spring.datasource.username=postgres
spring.datasource.password=mot_de_passe
spring.jpa.hibernate.ddl-auto=update
 ```
4. Lancer l’application avec Maven :
 ```
mvn spring-boot:run
```
5. Accéder à Swagger UI pour tester les endpoints :
```
http://localhost:8080/swagger-ui.html
```

| Méthode | Endpoint           | Description                            |
| ------- | ------------------ | -------------------------------------- |
| POST    | /api/products      | Crée un nouveau produit                |
| GET     | /api/products      | Récupère la liste paginée des produits |
| PUT     | /api/products/{id} | Met à jour un produit existant         |
| DELETE  | /api/products/{id} | Supprime un produit                    |


Auteur

Malaïka Ladéesse Assondji

License

Projet open-source, libre d’utilisation.