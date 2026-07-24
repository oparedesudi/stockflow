# Arquitectura propuesta

StockFlow utilizará una arquitectura web por capas semejante a la de TurnOn,
adaptada al dominio de inventarios.

## Capas

1. Presentación: HTML, CSS y JavaScript.
2. Controladores: Servlets.
3. Modelo: entidades Java.
4. Acceso a datos: DAO y JDBC.
5. Persistencia: MySQL.

```text
Frontend web
    ↓ HTTP/JSON
Servlets
    ↓
Validaciones
    ↓
DAO / JDBC
    ↓
MySQL
```

## Entidades preliminares

- Usuario
- Categoría
- Producto
- Proveedor
- Movimiento
- Detalle de movimiento
