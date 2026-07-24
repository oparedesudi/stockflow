# Instalación inicial

## Requisitos

- JDK 21
- Apache Maven
- Apache Tomcat 9
- MySQL o XAMPP
- NetBeans 29 o IDE compatible
- Postman

## Base de datos

Ejecute `02_Base_Datos/stockflow.sql`.

## Backend

Abra `03_API_Backend/StockFlowAPI` y ejecute:

```bash
mvn clean package
```

Despliegue el WAR y consulte:

```text
http://localhost:8080/StockFlowAPI/health
```

## Frontend

Abra `04_Frontend_Web/StockFlowWeb/index.html`.
