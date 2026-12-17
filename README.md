# 🛒 Tienda Deportiva - Backend API REST

API RESTful desarrollada con **Java 21** y **Spring Boot** para la gestión del catálogo de una tienda deportiva, con persistencia en **PostgreSQL** contenerizado mediante **Docker Compose**.

---

## 🚀 Tecnologías y Arquitectura

* **Lenguaje:** Java 21 (uso de `records` para DTOs)
* **Framework:** Spring Boot (Spring Web, Spring Data JPA, Bean Validation)
* **Base de Datos:** PostgreSQL 16 (Docker)
* **Arquitectura en Capas:**
  * `Controller` (`ProductoController`): Exposición de endpoints REST, manejo de códigos HTTP con `ResponseEntity` y validación de entrada (`@Valid`).
  * `Service` (`ProductoService`): Lógica de negocio y mapeo entre `ProductoDTO` y la entidad `Producto`.
  * `Repository` (`ProductoRepository`): Acceso a datos mediante Spring Data JPA y *Query Methods* derivados.
  * `Config / Seeding` (`DataLoader`): Carga automática del catálogo inicial (`CommandLineRunner` + SLF4J `Logger`) si la base está vacía.

---

## 🛠️ Requisitos Previos

* **Java JDK 21** o superior
* **Docker Desktop** (para levantar la base de datos PostgreSQL)

---

## ⚙️ Cómo ejecutar el proyecto en local

1. **Clonar el repositorio:**
   ```bash
   git clone https://github.com
   cd tienda-deportiva-backend
   ```

2. **Levantar PostgreSQL con Docker Compose:**
   ```bash
   docker compose up -d
   ```
   *(La base de datos quedará escuchando en `localhost:5433`).*

3. **Ejecutar la aplicación Spring Boot:**
   * En Windows (PowerShell):
     ```powershell
     .\mvnw spring-boot:run
     ```
   * En Linux / Mac:
     ```bash
     ./mvnw spring-boot:run
     ```

Al iniciar por primera vez, `DataLoader` cargará automáticamente **6 productos deportivos** en PostgreSQL.

---

## 📡 Endpoints Disponibles (`/api/productos`)

| Método | Ruta | Descripción | Respuesta |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/productos` | Lista todos los productos del catálogo | `200 OK` |
| `GET` | `/api/productos?nombre=pelota` | Filtra productos por nombre (*case-insensitive*) | `200 OK` |
| `GET` | `/api/productos/{id}` | Obtiene el detalle de un producto por su ID | `200 OK` / `404 Not Found` |
| `POST` | `/api/productos` | Crea un nuevo producto (valida campos con `@Valid`) | `200 OK` / `400 Bad Request` |
| `PUT` | `/api/productos/{id}` | Actualiza un producto existente | `200 OK` / `404 Not Found` / `400 Bad Request` |
| `DELETE` | `/api/productos/{id}` | Elimina un producto por su ID | `204 No Content` / `404 Not Found` |

### Ejemplo de JSON para `POST` / `PUT`:
```json
{
  "nombre": "Pelota Profesional FIFA Pro",
  "descripcion": "Nro 5 termosellada de alta precisión",
  "precio": 85000.0,
  "imagen": "https://unsplash.com"
}
```

