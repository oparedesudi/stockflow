# StockFlow

**Sistema web de gestión de inventarios y movimientos logísticos**

StockFlow es un proyecto de portafolio orientado al registro y control de
productos, categorías, proveedores, entradas, salidas y existencias.

Esta entrega corresponde a la **versión 0.1: estructura inicial del repositorio**.

> Estado: base documental y técnica preparada para iniciar el desarrollo.
> Todavía no corresponde al sistema funcional completo.

## Objetivo

Construir una aplicación web que permita mantener trazabilidad sobre el
inventario de una organización, reducir errores en el registro de existencias
y facilitar la consulta de movimientos.

## Alcance previsto para la versión 1.0

- Autenticación de usuarios.
- Gestión de categorías.
- Gestión de productos.
- Gestión de proveedores.
- Registro de entradas y salidas.
- Consulta de existencias.
- Historial de movimientos.
- Alertas de inventario mínimo.
- Panel básico de indicadores.

## Tecnologías previstas

- Java 21
- Java Servlets y Tomcat 9
- Maven
- MySQL
- HTML5, CSS3 y JavaScript
- Postman
- Git y GitHub

## Estructura

```text
StockFlow
├── 00_INDEX
├── 01_Documentacion
├── 02_Base_Datos
├── 03_API_Backend
├── 04_Frontend_Web
├── 05_Postman
├── 06_Evidencias
├── 07_Recursos
├── .gitignore
├── CHANGELOG.md
├── LICENSE
└── README.md
```

Consulte el detalle en
[`00_INDEX/INDEX_PROYECTO.md`](00_INDEX/INDEX_PROYECTO.md).

## Prueba inicial

### Backend

1. Abra `03_API_Backend/StockFlowAPI` como proyecto Maven.
2. Configure JDK 21 y Apache Tomcat 9.
3. Compile y despliegue el archivo WAR.
4. Consulte:

```text
http://localhost:8080/StockFlowAPI/health
```

### Frontend

Abra:

```text
04_Frontend_Web/StockFlowWeb/index.html
```

En la versión 0.1 es una página de presentación, todavía sin integración con
la API.

### Base de datos

Ejecute:

```text
02_Base_Datos/stockflow.sql
```

## Versiones previstas

- **v0.1** — Estructura inicial.
- **v0.5** — Backend funcional y pruebas.
- **v0.8** — Interfaz web integrada.
- **v1.0** — Versión funcional documentada.

## Autor

**Oscar Andrés Paredes Hernández**  
Proyecto de portafolio — Análisis y Desarrollo de Software  
Bogotá D.C., Colombia
