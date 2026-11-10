# catalog-api

API REST del catálogo de productos, desarrollada con Java 25 y Spring Boot 4.

Aplicación de ejemplo del programa experto *Contenedores con Docker y orquestación con Docker
Compose*. El repositorio parte de una API mínima y funcional, y evoluciona versión a versión junto
con el curso: se empaqueta en una imagen de contenedor, se conecta a una base de datos PostgreSQL,
se orquesta con Docker Compose y se prepara para un entorno productivo.

## Requisitos

| Herramienta | Versión | Comprobación |
|---|---|---|
| JDK | 25 (por ejemplo, Eclipse Temurin 25) | `java -version` debe mostrar `25` |

No es necesario instalar Gradle: el wrapper incluido (`gradlew`) descarga la versión 9.8.2 la
primera vez que se ejecuta.

## Ejecución

Desde la raíz del repositorio, en Linux o macOS:

```bash
./gradlew bootRun
```

En Windows (PowerShell o símbolo del sistema):

```bat
.\gradlew.bat bootRun
```

La API queda disponible en el puerto 8080:

| Recurso | Dirección |
|---|---|
| API | http://localhost:8080/api/products |
| Swagger UI | http://localhost:8080/swagger-ui.html |
| Especificación OpenAPI | http://localhost:8080/api-docs |

Los datos se guardan en memoria: cada arranque comienza con cinco productos de ejemplo.

## Endpoints

| Método | Ruta | Descripción |
|---|---|---|
| GET | `/api/products` | Lista los productos |
| GET | `/api/products/{id}` | Obtiene un producto |
| POST | `/api/products` | Crea un producto |
| PUT | `/api/products/{id}` | Actualiza un producto |
| DELETE | `/api/products/{id}` | Elimina un producto |

Swagger UI permite probar todos los endpoints desde el navegador en cualquier sistema operativo.
Como alternativa, con `curl` en una terminal Bash (Linux, macOS o WSL2):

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
