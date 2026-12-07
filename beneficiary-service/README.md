# Beneficiary Service

Microservice de gestion des bénéficiaires avec Spring Boot, Axon Framework, CQRS et Event Sourcing.

## Démarrage local

Depuis la racine du projet Maven :

```powershell
docker compose up -d
docker compose ps
mvn -pl beneficiary-service spring-boot:run
```

Docker Compose démarre Axon Server, PostgreSQL et pgAdmin. Le nom du nœud Axon est fixé à `beneficiary-axonserver` et son adresse de connexion côté hôte est `localhost`. L'application Spring Boot tourne sur la machine locale et utilise PostgreSQL et Axon Server via les ports publiés.

| Outil | Adresse |
| --- | --- |
| API bénéficiaires | `http://localhost:8081/api/beneficiaries` |
| Swagger UI | `http://localhost:8081/swagger-ui/index.html` |
| Spécification OpenAPI | `http://localhost:8081/v3/api-docs` |
| Axon Server | `http://localhost:8024` |
| Axon Server gRPC | `localhost:8124` |
| pgAdmin | `http://localhost:8088` |
| PostgreSQL | `localhost:5432`, base `beneficiaries_db` |

Connexion pgAdmin : `charly@gmail.com` / `Lyrach`. Ajouter un serveur avec le nom d'hôte `postgres`, le port `5432`, la base `beneficiaries_db`, l'utilisateur `admin` et le mot de passe `1234`.

## API

Créer un bénéficiaire : `POST /api/beneficiaries`

```json
{
  "lastName": "El Amrani",
  "firstName": "Salma",
  "rib": "123456789012345678901234",
  "personType": "PHYSICAL"
}
```

Le type de personne accepte `PHYSICAL` ou `LEGAL`. Pour cette POC, le contrôle privé du RIB simule le service bancaire externe et vérifie le format de 24 chiffres. Une création valide répond `201 Created` avec l'identifiant généré. La projection de lecture est mise à jour de façon asynchrone ; elle peut donc apparaître avec un léger délai dans les requêtes GET.

Lister : `GET /api/beneficiaries`  
Consulter : `GET /api/beneficiaries/{id}`

Les identifiants fournis dans Compose sont destinés au développement local. L'application peut être configurée avec `DB_URL`, `DB_USER`, `DB_PASSWORD` et `AXON_SERVER`.
