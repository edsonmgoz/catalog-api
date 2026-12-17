# catalog-api

API REST del catálogo de productos, desarrollada con Java 25 y Spring Boot 4.

Aplicación de ejemplo del programa experto *Contenedores con Docker y orquestación con Docker
Compose*. El repositorio parte de una API mínima y funcional, y evoluciona versión a versión junto
con el curso: se empaqueta en una imagen de contenedor, se conecta a una base de datos PostgreSQL,
se orquesta con Docker Compose y se prepara para un entorno productivo.

## Requisitos

| Herramienta | Versión | Comprobación |
|---|---|---|
| Docker | Docker Desktop o Docker Engine actual | `docker version` debe mostrar `Client` y `Server` |

La imagen se compila dentro de Docker: no hace falta instalar Java ni Gradle. Solo para ejecutar
la API fuera de un contenedor se necesita un JDK 25 (por ejemplo, Eclipse Temurin 25); el wrapper
incluido (`gradlew`) descarga Gradle 9.8.2 la primera vez que se ejecuta.

## Ejecución con Docker Compose

Desde la raíz del repositorio, en una terminal Bash (Linux, macOS, WSL 2 o Git Bash). En Git Bash
se ejecuta antes `export MSYS_NO_PATHCONV=1`, para que no convierta las rutas que empiezan con `/`.

El archivo `compose.yaml` levanta la API con la imagen publicada `edsonmgoz/catalog-api:0.3.0` y
PostgreSQL 18.7. La configuración se toma de un archivo `.env`, que no se versiona: se crea a
partir de `.env.example` y se completa la contraseña.

```bash
cp .env.example .env
```

```dotenv
DB_NAME=catalog
DB_USER=catalog
DB_PASSWORD=una-contraseña
```

```bash
docker compose up -d
docker compose ps
```

La API queda disponible en el puerto 8080 (se cambia con `API_PORT` en el `.env`):

| Recurso | Dirección |
|---|---|
| API | http://localhost:8080/api/products |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Especificación OpenAPI | http://localhost:8080/api-docs |
| Estado de salud | http://localhost:8080/actuator/health |

Al arrancar sobre una base vacía, Flyway crea el esquema y carga cinco productos de ejemplo. Los
datos se guardan en el volumen `catalog_pgdata` y se conservan con `docker compose down`;
`docker compose down -v` los elimina.

Para construir la imagen desde el código en lugar de descargarla:

```bash
docker build -t catalog-api:0.3.0 .
```

## Configuración

La conexión a la base de datos se define solo con variables de entorno:

| Variable | Obligatoria | Valor por defecto |
|---|---|---|
| `DB_HOST` | Sí | |
| `DB_PORT` | No | `5432` |
| `DB_NAME` | Sí | |
| `DB_USER` | Sí | |
| `DB_PASSWORD` | Sí | |

El puerto de la API dentro del contenedor se cambia con `SERVER_PORT` (por defecto, `8080`).

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/products` | Lista los productos |
| GET | `/api/products/{id}` | Obtiene un producto |
| POST | `/api/products` | Crea un producto |
| PUT | `/api/products/{id}` | Actualiza un producto |
| DELETE | `/api/products/{id}` | Elimina un producto |
| GET | `/actuator/health` | Estado general de la aplicación |
| GET | `/actuator/health/liveness` | Indica si el proceso está vivo |
| GET | `/actuator/health/readiness` | Indica si puede atender peticiones; incluye la base de datos |

`readiness` responde `503` mientras la base de datos no está disponible; `liveness` sigue en
`200`. El detalle de cada componente se muestra con `MANAGEMENT_ENDPOINT_HEALTH_SHOW_DETAILS=always`.

Swagger UI permite probar todos los endpoints desde el navegador en cualquier sistema operativo.
Como alternativa, con `curl` en una terminal Bash:

```bash
curl -i -X POST http://localhost:8080/api/products \
  -H "Content-Type: application/json" \
  -d '{"name": "Webcam HD", "price": 59.90, "stock": 15}'
```

## Estructura

```
src/main/java/io/github/edsonmgoz/catalog
├── presentation    controlador REST, request y response
├── domain          entidad, mapper y servicio
├── data            repositorio JPA
├── exception       excepciones y manejador de errores
└── config          configuración de OpenAPI

src/main/resources
├── application.yaml
└── db/migration    migraciones de Flyway
```

## Versiones

Los cambios de cada versión se describen en [CHANGELOG.md](CHANGELOG.md).
