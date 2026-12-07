# Flusso — TechNova Solutions (Backend API)

Plataforma web para la gestión integral de incidencias tecnológicas de **TechNova Solutions**. Este repositorio contiene la **API REST** desarrollada con **Spring Boot**, **Spring Data JPA**, **MySQL**, **Spring Security + JWT** y **Swagger / OpenAPI**.

- **Documento completo de requerimientos y análisis:** [docs/documentacion-requerimientos.md](docs/documentacion-requerimientos.md)
- **Referencia de endpoints:** [docs/api-endpoints.md](docs/api-endpoints.md)
- **Repositorio Backend:** https://github.com/Randolh/Flusso_Backend
- **Repositorio Frontend:** https://github.com/Randolh/Flusso_Frontend

---

## Integrantes

- Stefanny Lisseth Estevez Solares — https://github.com/StefannyEstevezSolares
- Lesli Mayerli Zuñiga Mendez — https://github.com/LeZuni
- Randolh Estuardo Tecún — https://github.com/Randolh

---

## Tecnologías utilizadas

- **Java 17** y **Maven Wrapper (`mvnw`)**
- **Spring Boot 4.1.3** (Web MVC, Data JPA, Security, Validation)
- **MySQL** (`mysql-connector-j`)
- **JWT (`jjwt` 0.13.0)** con hashing de contraseñas mediante **BCrypt**
- **Springdoc OpenAPI / Swagger UI** (`springdoc-openapi-starter-webmvc-ui` 3.2.0)

---

## Arquitectura del proyecto

El backend implementa una arquitectura **Package by Feature** organizada por capas de responsabilidad dentro de `src/main/java/campus/project/technova_solutions/`:

```text
technova_solutions/
├── auth/        # Registro, inicio de sesión y emisión de JWT (AuthController, AuthService, DTOs)
├── user/        # Gestión de usuarios, técnicos activos y cambio de rol/estado
├── ticket/      # CRUD de tickets, filtros, paginación, asignación y ciclo de vida
├── comment/     # Comentarios cronológicos sobre tickets activos
├── history/     # Registro inmutable de transiciones de estado
├── report/      # Indicadores de resumen, métricas por técnico y resolución semanal
├── audit/       # Bitácora de operaciones administrativas
├── security/    # Configuración de Spring Security, CORS, filtro JWT y JwtService
├── exception/   # Manejo centralizado de excepciones (GlobalExceptionHandler)
├── config/      # Inicialización/seed de usuarios base y configuración OpenAPI
├── common/      # DTO genérico de respuestas paginadas (PaginaResponseDto)
└── enums/       # Estados, prioridades, categorías y roles del sistema
```

**Capas por módulo:**
1. **Controller:** Recepción de solicitudes HTTP, validación de entrada (`@Valid`) y códigos de estado apropiados.
2. **Service:** Lógica de negocio, validación de permisos por rol/propiedad y máquina de estados (`ABIERTA -> ASIGNADA -> EN_PROCESO -> RESUELTA -> CERRADA`).
3. **Repository:** Acceso a datos sobre MySQL con **Spring Data JPA**.
4. **Entity / DTO:** Modelos persistentes y objetos de transferencia desacoplados para peticiones y respuestas.

---

## Roles del sistema

- **`ADMIN`:** Consulta todos los tickets, lista técnicos activos, asigna y reasigna técnicos, gestiona usuarios (creación, rol y estado), consulta estadísticas generales/avanzadas, revisa el historial de cualquier ticket y consulta la bitácora de auditoría.
- **`TECHNICIAN`:** Consulta sus tickets asignados, visualiza su detalle e historial, cambia el estado (`ASIGNADA -> EN_PROCESO -> RESUELTA`) y agrega comentarios en tickets activos asignados.
- **`USER`:** Se registra e inicia sesión, crea tickets, edita sus tickets mientras estén `ABIERTA` y sin asignar, comenta sus tickets activos, consulta su historial y confirma el cierre (`RESUELTA -> CERRADA`).

*(El registro público asigna automáticamente el rol `USER`. Los roles `ADMIN` y `TECHNICIAN` se aprovisionan mediante el seed inicial o desde administración).*

---

## Requisitos previos

- **Java JDK 17** o superior
- **MySQL 8.x**
- **Git**

---

## Instalación y configuración

1. Clonar el repositorio e ingresar a la carpeta del proyecto:
   ```bash
   git clone https://github.com/Randolh/Flusso_Backend.git
   cd Flusso_Backend
   ```

2. Crear el archivo `src/main/resources/application.properties` a partir de `src/main/resources/application.properties.example`:
   ```bash
   cp src/main/resources/application.properties.example src/main/resources/application.properties
   ```

3. Configurar las variables en `application.properties` (o mediante variables de entorno del sistema):

| Propiedad | Descripción | Ejemplo |
| :--- | :--- | :--- |
| `spring.datasource.url` | URL de conexión a MySQL | `jdbc:mysql://localhost:3306/technova_db` |
| `spring.datasource.username` | Usuario de MySQL | `root` |
| `spring.datasource.password` | Contraseña de MySQL | `tu_password` |
| `jwt.secret` | Clave secreta en Base64 (mínimo 256 bits) | *(Base64 de 32+ bytes)* |
| `jwt.expiration` | Expiración del JWT en milisegundos | `3600000` (1 hora) |
| `app.cors.allowed-origins` | Orígenes permitidos para el frontend | `http://localhost:5500,http://127.0.0.1:5500` |
| `ADMIN_NAME`, `ADMIN_EMAIL`, `ADMIN_PASSWORD` | Credenciales opcionales para el seed inicial de `ADMIN` | Variables de entorno |
| `TECH_NAME`, `TECH_EMAIL`, `TECH_PASSWORD` | Credenciales opcionales para el seed inicial de `TECHNICIAN` | Variables de entorno |

4. Para generar una clave segura para `jwt.secret` en Base64 (32 bytes / 256 bits) usando OpenSSL:
   ```bash
   openssl rand -base64 32
   ```
   Copia la cadena generada y asígnala a `jwt.secret` en `application.properties` (sin compartirla en el repositorio).

---

## Preparación de MySQL

1. Crear la base de datos en MySQL:
   ```sql
   CREATE DATABASE IF NOT EXISTS technova_db;
   ```

2. Al iniciar Spring Boot con `spring.jpa.hibernate.ddl-auto=update`, Hibernate creará las tablas automáticamente (`usuarios`, `tickets`, `comentarios`, `historial_cambios`, `registros_auditoria`).
3. Opcionalmente, para cargar datos de prueba iniciales, ejecutar el script incluido en `docs/data-seed.sql`:
   ```bash
   mysql -u <usuario> -p technova_db < docs/data-seed.sql
   ```

---

## Ejecución del backend

```bash
./mvnw spring-boot:run
```

La API quedará disponible en `http://localhost:8080`.

---

## Documentación Swagger (OpenAPI)

Con el servidor en ejecución, la documentación interactiva se consulta en:

- `http://localhost:8080/swagger-ui/index.html`

Para probar endpoints protegidos, inicia sesión en `POST /api/auth/login`, copia el campo `token` de la respuesta y pégalo en el botón **Authorize** de Swagger UI.

---

## Evidencias de funcionamiento

### Documentación Swagger
![Swagger UI](screenshots/sc_swagger.png)

### Base de datos MySQL
![Base de datos MySQL](screenshots/sc_db.png)
