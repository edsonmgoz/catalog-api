# Changelog

Todos los cambios notables de este proyecto se documentan en este archivo.

El formato está basado en [Keep a Changelog](https://keepachangelog.com/es-ES/1.1.0/) y el proyecto
se adhiere al [Versionado Semántico](https://semver.org/lang/es/).

## [Unreleased]

## [0.3.0] - 2026-12-17

### Added

- Spring Boot Actuator con el endpoint `/actuator/health` y los grupos `liveness` y `readiness`;
  `readiness` incluye la conexión a la base de datos.
- `compose.yaml` para levantar la API y PostgreSQL con Docker Compose, con la configuración en un
  archivo `.env`.
- `.env.example` con las variables que necesita `compose.yaml`.
- `curl` en la imagen, para el healthcheck del contenedor.

### Changed

- El README describe la ejecución con Docker Compose y los endpoints de salud.
- `.dockerignore` excluye el archivo `.env` del contexto de build.

## [0.2.0] - 2026-12-11

### Added

- `Dockerfile` de dos etapas: compilación con JDK 25 y ejecución con JRE 25.
- `.dockerignore` para excluir del contexto de build la caché de Gradle, `build` y los archivos de
  los editores.
- Conexión a PostgreSQL configurable con las variables `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER` y
  `DB_PASSWORD`.

### Changed

- La base de datos pasa de H2 en memoria a PostgreSQL; los datos se conservan entre reinicios.
- El README describe la ejecución con Docker y la configuración por variables de entorno.

### Removed

- Base de datos H2.

## [0.1.0] - 2026-12-06

### Added

- CRUD de productos en `/api/products`.
- Base de datos H2 en memoria con migraciones de Flyway y cinco productos de ejemplo.
- Validación de entrada y errores en formato RFC 9457.
- Swagger UI en `/swagger-ui.html` y especificación OpenAPI en `/api-docs`.
- Pruebas del controlador y del servicio.

[Unreleased]: https://github.com/edsonmgoz/catalog-api/compare/v0.3.0...HEAD
[0.3.0]: https://github.com/edsonmgoz/catalog-api/compare/v0.2.0...v0.3.0
[0.2.0]: https://github.com/edsonmgoz/catalog-api/compare/v0.1.0...v0.2.0
[0.1.0]: https://github.com/edsonmgoz/catalog-api/releases/tag/v0.1.0
