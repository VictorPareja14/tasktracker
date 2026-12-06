# TaskTracker Pro

Aplicación de gestión de tareas con autenticación, dashboard y CRUD de tareas.
Backend en **Java 21 + Spring Boot + PostgreSQL**, frontend en **Angular**, todo
dockerizado y levantable con un solo comando.

##  Stack

| Capa | Tecnología |
|---|---|
| **Backend** | Java 21, Spring Boot, Spring Data JPA, Spring Security (Basic Auth) |
| **Frontend** | Angular, TypeScript, CSS |
| **Base de datos** | PostgreSQL 16 |
| **Infraestructura** | Docker, Docker Compose, Nginx |

##  Cómo levantar el proyecto

**Requisito:** tener Docker y Docker Compose instalados.

## Base de Datos (PostgreSQL)

El proyecto incluye un contenedor de PostgreSQL 16 configurado para desarrollo local. Al levantar el proyecto con `docker-compose up --build -d`, la base de datos se inicializa automáticamente con las siguientes credenciales:

| Parámetro | Valor |
| :--- | :--- |
| **Host** | `localhost` (o `tasktracker-postgres` si accedes desde otro contenedor) |
| **Puerto** | `5432` |
| **Usuario** | `admin` |
| **Contraseña** | `admin` |
| **Base de Datos** | `taskdb` |

### 🛠️ ¿Cómo conectarse vía terminal (psql)?
Si necesitas ejecutar consultas SQL directamente (por ejemplo, para crear un usuario administrador manualmente), puedes acceder a la consola de Postgres usando el siguiente comando de Docker:

```bash

git clone https://github.com/VictorPareja14/tasktracker.git
cd tasktracker
docker-compose up --build -d
docker exec -it tasktracker-postgres psql -U admin -d taskdb
