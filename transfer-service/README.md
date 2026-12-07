# Transfer Service

Microservice de création et de suivi des virements avec CQRS et Event Sourcing.

## Démarrage local

Depuis la racine du projet Maven :

```powershell
mvn -pl transfer-service spring-boot:run
```

Ce service n'utilise pas Axon Server. Axon écrit les événements et les tokens de projection dans une base H2 fichier persistante sous `transfer-service/data/transfer-service`.

| Outil | Adresse |
| --- | --- |
| Swagger UI | `http://localhost:8082/swagger-ui/index.html` |
| OpenAPI | `http://localhost:8082/v3/api-docs` |
| Console H2 | `http://localhost:8082/h2-console` |

Dans la console H2, utiliser l'URL `jdbc:h2:file:./data/transfer-service`, l'utilisateur `sa` et un mot de passe vide.

## API

- `POST /api/transfers` crée un virement avec le statut initial `PENDING`.
- `PUT /api/transfers/{transferId}/status` fait passer un virement `PENDING` vers `EXECUTED`, `REJECTED` ou `CANCELED`. Ces états sont terminaux.
- `GET /api/transfers` liste les virements projetés.
- `GET /api/transfers/{transferId}` consulte un virement.

Le montant doit dépasser 100 DH. Pour cette POC, le contrôle privé du solde simule un service bancaire qui renvoie 5 000 DH pour un RIB source de 24 chiffres.
