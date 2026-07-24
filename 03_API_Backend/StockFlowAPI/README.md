# StockFlowAPI

Backend inicial del proyecto.

## Endpoint disponible

```text
GET /StockFlowAPI/health
```

Respuesta esperada:

```json
{
  "status": "ok",
  "application": "StockFlowAPI",
  "version": "0.1.0",
  "message": "API disponible. Estructura inicial del proyecto."
}
```

## Variables de entorno

- `STOCKFLOW_DB_URL`
- `STOCKFLOW_DB_USER`
- `STOCKFLOW_DB_PASSWORD`
