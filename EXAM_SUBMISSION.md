# EXAM_SUBMISSION — Gestión de Acuerdos de Nivel de Servicio (SLA)

**Rama:** `feature/randolh-exam/SLA`  
**Alcance:** Backend (`Flusso_Backend`)

---

## Archivos Creados

- [src/main/java/campus/project/technova_solutions/ticket/SlaStatusResponseDto.java](src/main/java/campus/project/technova_solutions/ticket/SlaStatusResponseDto.java)  
  DTO con los campos `minutosRestantes`, `estaVencido` y `porcentajeConsumido`.
- [EXAM_SUBMISSION.md](EXAM_SUBMISSION.md)  
  Documento de resumen de entrega para verificación.

## Archivos Modificados

- [src/main/java/campus/project/technova_solutions/ticket/Ticket.java](src/main/java/campus/project/technova_solutions/ticket/Ticket.java)  
  - Agregado el campo persistido `fechaLimiteResolucion` (`fecha_limite_resolucion`).
  - Agregado cálculo automático en `@PrePersist` y helper `calcularFechaLimite(...)` según prioridad (`CRITICA`: +4h, `ALTA`: +8h, `MEDIA`: +24h, `BAJA`: +48h).
  - Agregado campo calculado `@Transient isSlaVencido()` respetando el congelamiento en `RESUELTA` o `CERRADA`.
- [src/main/java/campus/project/technova_solutions/ticket/TicketResponseDto.java](src/main/java/campus/project/technova_solutions/ticket/TicketResponseDto.java)  
  - Incluidos `fechaLimiteResolucion` y `slaVencido` en la respuesta de tickets.
- [src/main/java/campus/project/technova_solutions/ticket/TicketRepository.java](src/main/java/campus/project/technova_solutions/ticket/TicketRepository.java)  
  - Agregada consulta JPQL `findTicketsVencidos(...)` filtrando por estados activos y `fechaLimiteResolucion < :ahora`.
- [src/main/java/campus/project/technova_solutions/ticket/TicketService.java](src/main/java/campus/project/technova_solutions/ticket/TicketService.java)  
  - Asignación de `fechaLimiteResolucion` en `crearTicket` y recálculo en `actualizarTicket`.
  - Implementación de `listarTicketsVencidos` (solo `ADMIN`) y `obtenerEstadoSla` (dueño, técnico asignado o `ADMIN`, con congelamiento en `RESUELTA`/`CERRADA`).
- [src/main/java/campus/project/technova_solutions/ticket/TicketController.java](src/main/java/campus/project/technova_solutions/ticket/TicketController.java)  
  - Exposición de `GET /api/tickets/vencidos` y `GET /api/tickets/{id}/sla-status`.
- [src/main/java/campus/project/technova_solutions/security/SecurityConfig.java](src/main/java/campus/project/technova_solutions/security/SecurityConfig.java)  
  - Restricción de `/api/tickets/vencidos` al rol `ADMIN`.
- [docs/data-seed.sql](docs/data-seed.sql)  
  - Cálculo de `fecha_limite_resolucion` según prioridad para los tickets semilla.

## Endpoints Implementados

| Método | Ruta | Acceso | Descripción |
| :--- | :--- | :--- | :--- |
| `GET` | `/api/tickets/vencidos` | `ADMIN` | Retorna la lista de tickets activos (`ABIERTA`, `ASIGNADA`, `EN_PROCESO`) cuya `fechaLimiteResolucion` es anterior a `LocalDateTime.now()`. |
| `GET` | `/api/tickets/{id}/sla-status` | Dueño del ticket, técnico asignado o `ADMIN` | Retorna `SlaStatusResponseDto` con `minutosRestantes`, `estaVencido` y `porcentajeConsumido`, congelando el tiempo en `fechaResolucion` si el ticket está `RESUELTA` o `CERRADA`. |
