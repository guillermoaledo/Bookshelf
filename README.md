# Bookshelf

Biblioteca personal para organizar libros, registrar el progreso de lectura y conservar valoraciones y notas.

## Alcance inicial

La primera versión estará orientada a un único usuario y permitirá:

- añadir libros manualmente;
- clasificarlos como pendientes, en lectura, terminados o abandonados;
- registrar el progreso de lectura;
- guardar valoraciones, etiquetas y notas personales;
- filtrar y ordenar la biblioteca.

La búsqueda mediante una API externa, las estadísticas y la autenticación se incorporarán en fases posteriores.

## Arquitectura prevista

```text
bookshelf/
├── frontend/   # Angular
├── backend/    # Spring Boot
└── compose.yaml
```

## Tecnologías

- Angular y TypeScript
- Java 21 y Spring Boot
- PostgreSQL
- Docker Compose

## Estado

El frontend Angular y la base del backend Spring Boot están configurados. El backend expone un
endpoint de salud en `GET /api/health` y utiliza PostgreSQL mediante Docker Compose.

## Desarrollo local

Levanta PostgreSQL desde la raíz:

```bash
docker compose up -d database
```

Inicia el backend:

```bash
cd backend
./mvnw spring-boot:run
```

En Windows PowerShell utiliza `./mvnw.cmd spring-boot:run`.
