# Referencia de Endpoints — Flusso API

Documentación generada a partir de los controladores y DTOs de **Flusso (`Flusso_Backend`)**.

- **URL base local:** `http://localhost:8080`
- **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
- **Autenticación:** Header `Authorization: Bearer <token>` en todos los endpoints protegidos.

---

## 1. Autenticación (`/api/auth`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/auth/register` | Público | Registra un usuario nuevo con rol `USER`. |
| `POST` | `/api/auth/login` | Público | Autentica credenciales y devuelve el token JWT y datos del usuario. |

**Reglas de registro (`RegisterRequestDto`):**
- `nombre`: obligatorio, entre 3 y 100 caracteres.
- `email`: obligatorio, formato de correo válido, máximo 150 caracteres.
- `password`: obligatorio, entre 8 y 72 caracteres, al menos 1 mayúscula, 1 minúscula, 1 número y 1 símbolo.

**Respuestas comunes:** `201` (registro creado), `200` (login exitoso), `400` (validación), `401` (credenciales inválidas), `409` (correo duplicado).

---

## 2. Usuarios (`/api/users`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/users/me` | Autenticado | Devuelve el perfil del usuario autenticado (`UserResponseDto`). |
| `GET` | `/api/users/technicians` | `ADMIN` | Lista los técnicos activos disponibles para asignación. |
| `GET` | `/api/users` | `ADMIN` | Lista todos los usuarios registrados. |
| `POST` | `/api/users` | `ADMIN` | Crea un usuario con rol específico (`USER`, `TECHNICIAN` o `ADMIN`) y registra auditoría. |
| `PATCH` | `/api/users/{id}/role` | `ADMIN` | Cambia el rol de un usuario (`CambiarRolRequestDto`). No permite modificar el propio rol (`409`). |
| `PATCH` | `/api/users/{id}/status` | `ADMIN` | Activa o desactiva un usuario (`CambiarEstadoUsuarioRequestDto`). No permite modificar la propia cuenta (`409`). |

---

## 3. Tickets (`/api/tickets`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tickets` | Autenticado | Lista tickets paginados (`PaginaResponseDto<TicketResponseDto>`) según visibilidad del rol. |
| `GET` | `/api/tickets/{id}` | Autenticado | Consulta el detalle de un ticket validando permisos de lectura. |
| `POST` | `/api/tickets` | Autenticado | Crea un ticket en estado inicial `ABIERTA` (`201`). |
| `PUT` | `/api/tickets/{id}` | Solicitante | Edita título, descripción, categoría o prioridad mientras siga `ABIERTA` y sin técnico asignado. |
| `PATCH` | `/api/tickets/{id}/assign` | `ADMIN` | Asigna o reasigna un técnico activo (`AsignarTecnicoRequestDto`). Pasa a `ASIGNADA`. |
| `PATCH` | `/api/tickets/{id}/status` | Técnico / Solicitante | Cambia el estado (`CambiarEstadoRequestDto`) respetando el ciclo de vida y registra historial. |

**Parámetros de consulta en `GET /api/tickets`:**
- `solicitanteId` (`Long`, solo `ADMIN`), `tecnicoId` (`Long`, solo `ADMIN`), `id` (`Long`), `search` (`String`)
- `status` (`ABIERTA`, `ASIGNADA`, `EN_PROCESO`, `RESUELTA`, `CERRADA`)
- `priority` (`BAJA`, `MEDIA`, `ALTA`, `CRITICA`)
- `category` (`HARDWARE`, `SOFTWARE`, `REDES`, `ACCESOS`, `OTROS`)
- `page` (default `0`), `size` (1–100, default `10`), `sort` (`id`, `fechaCreacion`, `fechaActualizacion`, `prioridad`, `estado`; default `fechaCreacion,desc`)

**Ciclo de vida permitido:**
`ABIERTA -> ASIGNADA -> EN_PROCESO -> RESUELTA -> CERRADA`

---

## 4. Comentarios (`/api/tickets/{ticketId}/comments`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tickets/{ticketId}/comments` | Autenticado | Lista comentarios en orden cronológico (`CommentResponseDto`). |
| `POST` | `/api/tickets/{ticketId}/comments` | Autenticado | Agrega un comentario (`CommentRequestDto`) a un ticket activo (rechaza `409` si está `CERRADA`). |

---

## 5. Historial de cambios (`/api/tickets/{ticketId}/history`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tickets/{ticketId}/history` | Autenticado | Devuelve el historial inmutable de cambios de estado (`HistorialCambioResponseDto`). |

---

## 6. Reportes (`/api/reports`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/reports/summary` | Autenticado | Devuelve conteo por estado (`ResumenDashboardResponseDto`) acotado al rol del usuario. |
| `GET` | `/api/reports/advanced` | `ADMIN` | Devuelve promedio global de horas de resolución, métricas por técnico y `resolucionSemanal` (`Lun`–`Dom`). |

**Parámetros opcionales en ambos endpoints:**
- `from` (`YYYY-MM-DD`, por defecto primer día del mes actual)
- `to` (`YYYY-MM-DD`, por defecto fecha actual)
- `all` (`boolean`, default `false`; si es `true` ignora `from`/`to` y consulta el histórico completo)

---

## 7. Auditoría (`/api/audit`)

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/audit` | `ADMIN` | Lista registros paginados de auditoría administrativa (`PaginaResponseDto<RegistroAuditoriaResponseDto>`). |

**Parámetros de consulta en `GET /api/audit`:**
- `entityType` (`String`), `entityId` (`Long`), `search` (`String`), `date` (`YYYY-MM-DD`), `page` (default `0`), `size` (1–100, default `20`).

---

## Códigos HTTP manejados globalmente

| Código | Significado |
| :--- | :--- |
| `200` | Consulta o actualización exitosa |
| `201` | Recurso creado |
| `400` | Validación o parámetros inválidos |
| `401` | Token ausente, inválido o expirado |
| `403` | Acceso denegado por rol o propiedad |
| `404` | Recurso no encontrado |
| `409` | Conflicto con reglas de negocio |
| `500` | Error interno inesperado |
