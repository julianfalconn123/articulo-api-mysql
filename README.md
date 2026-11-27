# API REST de Gestión de Artículos (`articulo-api-mysql`)

Aplicación backend monolítica desarrollada en **Java 17** con **Spring Boot 3**, diseñada bajo una arquitectura en capas (`Controller`, `Service`, `Repository`, `Model`) para administrar un catálogo de artículos con persistencia relacional en **MySQL** mediante **Spring Data JPA** e **Hibernate**.

---

## 1. Tecnologías Utilizadas

| Tecnología | Versión / Detalle | Finalidad |
| :--- | :--- | :--- |
| **Java** | 17 | Lenguaje principal de desarrollo |
| **Spring Boot** | 3.2.5 | Framework de configuración y ejecución |
| **Maven** | 3.8+ | Gestión de dependencias y construcción |
| **Spring Web** | Incluido en Boot 3.2.5 | Exposición de endpoints HTTP REST y serialización JSON |
| **Spring Data JPA / Hibernate** | Incluido en Boot 3.2.5 | Mapeo objeto-relacional (ORM) y acceso a datos |
| **MySQL** | 8.x | Motor de base de datos relacional |
| **Postman** | — | Cliente HTTP para pruebas de integración |

---

## 2. Requisitos Previos

Para compilar y ejecutar este proyecto en tu entorno local necesitas contar con:

1. **JDK 17** instalado y configurado en la variable de entorno `JAVA_HOME`.
2. **Apache Maven** instalado (o utilizar la extensión de Maven de tu IDE como Visual Studio Code / IntelliJ IDEA).
3. **Servidor MySQL 8.x** en ejecución en el puerto `3306`.
4. **Postman** (opcional, recomendado para ejecutar las pruebas de los endpoints).

---

## 3. Configuración de la Base de Datos (`articulos_db`)

1. Abre tu cliente MySQL (MySQL Workbench, DBeaver o consola CLI) y ejecuta la siguiente sentencia para crear el esquema antes de iniciar la aplicación:

```sql
CREATE DATABASE articulos_db;
```

2. Verifica las credenciales en el archivo `src/main/resources/application.properties` (sin subir contraseñas privadas al repositorio público):

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/articulos_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

> **Nota:** Con la propiedad `spring.jpa.hibernate.ddl-auto=update`, Hibernate creará o actualizará automáticamente la tabla `articulo` (`id BIGINT AUTO_INCREMENT PRIMARY KEY`, `nombre VARCHAR(255)`, `precio DOUBLE`) al levantar el servidor.

---

## 4. Estructura del Proyecto

```text
articulo-api-mysql/
├── pom.xml
└── src/
    └── main/
        ├── java/com/ejemplo/articulos/
        │   ├── ArticuloApiApplication.java
        │   ├── controller/
        │   │   └── ArticuloController.java
        │   ├── model/
        │   │   └── Articulo.java
        │   ├── repository/
        │   │   └── ArticuloRepository.java
        │   └── service/
        │       ├── ArticuloService.java
        │       └── ArticuloServiceImpl.java
        └── resources/
            └── application.properties
```

---

## 5. Pasos de Ejecución

1. Clona el repositorio y sitúate en la carpeta raíz del proyecto:
   ```bash
   git clone <URL_DEL_REPOSITORIO>
   cd articulo-api-mysql
   ```
2. Asegúrate de que el servicio de MySQL esté activo y que la base de datos `articulos_db` haya sido creada.
3. Ejecuta la aplicación utilizando Maven:
   ```bash
   mvn spring-boot:run
   ```
   *(Alternativamente, desde Visual Studio Code puedes abrir `ArticuloApiApplication.java` y presionar **Run**).*
4. El servidor embebido Tomcat iniciará por defecto en:
   `http://localhost:8080`

---

## 6. Endpoints Disponibles

Ruta base: `http://localhost:8080/api/articulos`

| Método HTTP | Endpoint | Método del Controlador | Descripción | Códigos de Respuesta |
| :---: | :--- | :--- | :--- | :--- |
| **GET** | `/api/articulos` | `listar()` | Obtiene el listado completo de artículos registrados (o lista vacía `[]`). | `200 OK` |
| **GET** | `/api/articulos/{id}` | `obtenerPorId(Long id)` | Consulta un artículo específico por su identificador único. | `200 OK` / `404 Not Found` |
| **POST** | `/api/articulos` | `crear(Articulo articulo)` | Registra un nuevo artículo y retorna el objeto con su `id` autogenerado. | `200 OK` |
| **PUT** | `/api/articulos/{id}` | `actualizar(Long id, Articulo articulo)` | Actualiza el nombre y precio de un artículo existente según su `id`. | `200 OK` / `404 Not Found` |
| **DELETE** | `/api/articulos/{id}` | `eliminar(Long id)` | Elimina un artículo de la base de datos mediante su `id`. | `204 No Content` / `404 Not Found` |

### Ejemplo de Cuerpo JSON (`POST` / `PUT`)

**Solicitud (`POST /api/articulos`):**
```json
{
  "nombre": "Teclado",
  "precio": 15000
}
```

**Respuesta (`200 OK`):**
```json
{
  "id": 1,
  "nombre": "Teclado",
  "precio": 15000.0
}
```

---

## 7. Grabación de Pruebas y Defensa

- **Enlace al video en YouTube:** `[Pegar aquí el link del video de la defensa antes del 4/12]`
