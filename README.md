# PoliMarket — Sistema de Gestión basado en Componentes

PoliMarket es un sistema de gestión que controla las operaciones de cinco áreas de negocio: **bodega, ventas, recursos humanos, proveedores y entregas**. Está desarrollado con una **arquitectura basada en componentes**, donde cada componente expone sus funcionalidades a través de una interfaz y un controlador REST, comunicándose entre sí únicamente por sus contratos.

## Stack tecnológico
- **Java 17**
- **Spring Boot 3.3**
- **Maven** (Maven Wrapper)
- **H2 Database** (en memoria)
- **Swagger / springdoc-openapi** (documentación de APIs)
- **Cliente Web:** HTML + JavaScript
- **Cliente Móvil/Consola:** Python (requests)

## Requisitos previos
- Java 17
- Maven Wrapper (`./mvnw`, incluido en el proyecto)
- Python 3 (para el cliente móvil)

## Cómo ejecutar el backend
Desde la raíz del proyecto:
```bash
./mvnw spring-boot:run