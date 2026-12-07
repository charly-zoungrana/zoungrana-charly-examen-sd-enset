# Chatbot Service

Assistant bancaire accessible par Telegram. Spring AI appelle les méthodes de lecture exposées en MCP par `beneficiary-service` et `transfer-service`.

## Configuration

Le service lit `.env` depuis son dossier ou depuis la racine Maven. Les variables utilisées sont :

```dotenv
OPEN_AI_KEY=...
TELEGRAM_TOKEN=...
```

`OPEN_AI_MODEL` et `TELEGRAM_BOT_USERNAME` sont facultatifs. Le modèle par défaut est `gpt-4o-mini`. Le bot peut être désactivé avec `TELEGRAM_ENABLED=false`.

## Démarrage local

Démarrer d'abord Axon Server, PostgreSQL, `beneficiary-service` et `transfer-service`, puis :

```powershell
mvn -pl chatbot-service spring-boot:run
```

Les URL MCP peuvent être redéfinies avec `BENEFICIARY_MCP_URL` et `TRANSFER_MCP_URL`. Les endpoints Streamable HTTP ont le chemin `/mcp`.

Dans Telegram, envoyer `/start` pour afficher l'aide, `/reset` pour effacer la mémoire de la conversation, puis poser une question sur les bénéficiaires ou les virements.

## Outils MCP exposés

| Service | Outil | Opération |
| --- | --- | --- |
| `beneficiary-service` | `list_beneficiaries` | Liste les bénéficiaires |
| `beneficiary-service` | `get_beneficiary_by_id` | Recherche par identifiant |
| `transfer-service` | `list_transfers` | Liste les virements et leurs états |
| `transfer-service` | `get_transfer_by_id` | Recherche par identifiant |

Les outils MCP sont en lecture seule et masquent les RIB sauf leurs quatre derniers chiffres.
