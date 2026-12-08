-- Datos de prueba para technova_db (últimos 5 meses hasta hoy)
-- Ejecutar después de arrancar el backend al menos una vez para que JPA cree las tablas.

USE technova_db;

SET @default_pass = COALESCE(
    (SELECT password FROM (SELECT password FROM usuarios WHERE email = 'admin@technova.com' LIMIT 1) AS t),
    '$2a$10$Q3kHxRhV8r17dKet/PjNN.qpLhxzGrriZXMMTb6kqD4eIhvof6CUy'
);

-- Usuarios
INSERT IGNORE INTO usuarios (nombre, email, password, rol, fecha_creacion, activo) VALUES
('Administrador Flusso', 'admin@technova.com',          @default_pass, 'ADMIN',      DATE_SUB(NOW(), INTERVAL 160 DAY), TRUE),
('Tecnico Flusso',       'tecnico@technova.com',        @default_pass, 'TECHNICIAN', DATE_SUB(NOW(), INTERVAL 158 DAY), TRUE),
('Carlos Méndez',        'carlos.tech@technova.com',    @default_pass, 'TECHNICIAN', DATE_SUB(NOW(), INTERVAL 150 DAY), TRUE),
('Lesli Zúñiga',         'lesli.tech@technova.com',     @default_pass, 'TECHNICIAN', DATE_SUB(NOW(), INTERVAL 120 DAY), TRUE),
('Elena Torres',         'elena.inactiva@technova.com', @default_pass, 'TECHNICIAN', DATE_SUB(NOW(), INTERVAL 155 DAY), FALSE),
('Randolh Tecún',        'randolh@tech.com',            @default_pass, 'USER',       DATE_SUB(NOW(), INTERVAL 150 DAY), TRUE),
('Claire Redfield',      'claire@technova.com',         @default_pass, 'USER',       DATE_SUB(NOW(), INTERVAL 140 DAY), TRUE),
('Stefanny Estevez',     'stefanny@technova.com',       @default_pass, 'USER',       DATE_SUB(NOW(), INTERVAL 100 DAY), TRUE),
('Marco Díaz',           'marco@technova.com',          @default_pass, 'USER',       DATE_SUB(NOW(), INTERVAL 60 DAY),  TRUE);

SELECT @admin_id := id FROM usuarios WHERE email = 'admin@technova.com' LIMIT 1;
SELECT @tech1_id := id FROM usuarios WHERE email = 'tecnico@technova.com' LIMIT 1;
SELECT @tech2_id := id FROM usuarios WHERE email = 'carlos.tech@technova.com' LIMIT 1;
SELECT @tech3_id := id FROM usuarios WHERE email = 'lesli.tech@technova.com' LIMIT 1;
SELECT @tech4_id := id FROM usuarios WHERE email = 'elena.inactiva@technova.com' LIMIT 1;
SELECT @user1_id := id FROM usuarios WHERE email = 'randolh@tech.com' LIMIT 1;
SELECT @user2_id := id FROM usuarios WHERE email = 'claire@technova.com' LIMIT 1;
SELECT @user3_id := id FROM usuarios WHERE email = 'stefanny@technova.com' LIMIT 1;
SELECT @user4_id := id FROM usuarios WHERE email = 'marco@technova.com' LIMIT 1;

-- Tickets (últimos 5 meses hasta el mes actual)
INSERT INTO tickets (titulo, descripcion, categoria, prioridad, estado, usuario_id, tecnico_id, fecha_creacion, fecha_actualizacion, fecha_resolucion) VALUES
('Falla en fuente de poder de estación contable',
 'El equipo de escritorio no enciende tras corte eléctrico breve en piso 2.',
 'HARDWARE', 'ALTA', 'CERRADA', @user1_id, @tech4_id,
 DATE_SUB(NOW(), INTERVAL 148 DAY), DATE_SUB(NOW(), INTERVAL 146 DAY), DATE_SUB(NOW(), INTERVAL 3516 HOUR)),

('Caída intermitente de enlace en recepción',
 'El switch principal pierde paquetes cada 15 minutos afectando teléfonos IP.',
 'REDES', 'CRITICA', 'CERRADA', @user2_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 142 DAY), DATE_SUB(NOW(), INTERVAL 141 DAY), DATE_SUB(NOW(), INTERVAL 3404 HOUR)),

('Instalación de suite ofimática en área legal',
 'Se requiere licencia y configuración de paquete ofimático para nuevo ingreso.',
 'SOFTWARE', 'MEDIA', 'CERRADA', @user1_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 135 DAY), DATE_SUB(NOW(), INTERVAL 133 DAY), DATE_SUB(NOW(), INTERVAL 3228 HOUR)),

('Permisos de carpeta compartida de auditoría',
 'El usuario necesita acceso de lectura al repositorio anual de facturas.',
 'ACCESOS', 'MEDIA', 'CERRADA', @user2_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 118 DAY), DATE_SUB(NOW(), INTERVAL 117 DAY), DATE_SUB(NOW(), INTERVAL 2826 HOUR)),

('Mantenimiento preventivo de impresora multifuncional',
 'Atasco frecuente de papel en bandeja 2 y limpieza de rodillos.',
 'HARDWARE', 'BAJA', 'CERRADA', @user3_id, @tech4_id,
 DATE_SUB(NOW(), INTERVAL 110 DAY), DATE_SUB(NOW(), INTERVAL 108 DAY), DATE_SUB(NOW(), INTERVAL 2616 HOUR)),

('Configuración de certificado SSL en portal interno',
 'Advertencia de certificado caducado al ingresar desde navegadores corporativos.',
 'REDES', 'ALTA', 'CERRADA', @user1_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 102 DAY), DATE_SUB(NOW(), INTERVAL 101 DAY), DATE_SUB(NOW(), INTERVAL 2440 HOUR)),

('Error 500 al generar reporte trimestral',
 'El módulo de facturación falla al exportar períodos mayores a 60 días.',
 'SOFTWARE', 'CRITICA', 'CERRADA', @user3_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 88 DAY), DATE_SUB(NOW(), INTERVAL 87 DAY), DATE_SUB(NOW(), INTERVAL 2107 HOUR)),

('Reemplazo de batería de laptop corporativa',
 'La batería dura menos de 20 minutos desconectada y presenta hinchazón leve.',
 'HARDWARE', 'ALTA', 'CERRADA', @user2_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 80 DAY), DATE_SUB(NOW(), INTERVAL 79 DAY), DATE_SUB(NOW(), INTERVAL 1910 HOUR)),

('Solicitud de punto de red en sala de capacitación',
 'Se habilitó nueva mesa de trabajo y requiere toma Ethernet activa.',
 'OTROS', 'BAJA', 'CERRADA', @user1_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 72 DAY), DATE_SUB(NOW(), INTERVAL 70 DAY), DATE_SUB(NOW(), INTERVAL 1714 HOUR)),

('Bloqueo de cuenta en directorio corporativo',
 'Múltiples intentos fallidos tras cambio de contraseña dejaron la cuenta bloqueada.',
 'ACCESOS', 'CRITICA', 'CERRADA', @user4_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 58 DAY), DATE_SUB(NOW(), INTERVAL 58 DAY), DATE_SUB(NOW(), INTERVAL 1390 HOUR)),

('Lentitud severa en cliente ERP',
 'El sistema tarda más de 40 segundos en abrir órdenes de compra.',
 'SOFTWARE', 'ALTA', 'CERRADA', @user3_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 50 DAY), DATE_SUB(NOW(), INTERVAL 48 DAY), DATE_SUB(NOW(), INTERVAL 1184 HOUR)),

('Configuración de VPN para trabajo remoto',
 'El cliente VPN no resuelve DNS internos al conectarse desde casa.',
 'REDES', 'MEDIA', 'CERRADA', @user4_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 42 DAY), DATE_SUB(NOW(), INTERVAL 41 DAY), DATE_SUB(NOW(), INTERVAL 1002 HOUR)),

('Teclado con teclas dañadas en recepción',
 'Varias teclas de función dejaron de responder tras derrame accidental.',
 'HARDWARE', 'MEDIA', 'RESUELTA', @user2_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 28 DAY), DATE_SUB(NOW(), INTERVAL 27 DAY), DATE_SUB(NOW(), INTERVAL 665 HOUR)),

('Actualización de permisos para módulo de inventarios',
 'Se requiere habilitar perfil de consulta para nuevo auxiliar de bodega.',
 'ACCESOS', 'BAJA', 'CERRADA', @user4_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 24 DAY), DATE_SUB(NOW(), INTERVAL 23 DAY), DATE_SUB(NOW(), INTERVAL 572 HOUR)),

('Cobertura débil de Wi-Fi en sala de juntas Norte',
 'Las videollamadas sufren cortes frecuentes cuando hay más de 6 personas.',
 'REDES', 'ALTA', 'RESUELTA', @user1_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 19 DAY), DATE_SUB(NOW(), INTERVAL 18 DAY), DATE_SUB(NOW(), INTERVAL 447 HOUR)),

('Monitor no enciende en oficina 204',
 'El LED parpadea un segundo al presionar encendido y se apaga por completo.',
 'HARDWARE', 'ALTA', 'ABIERTA', @user1_id, NULL,
 DATE_SUB(NOW(), INTERVAL 3 HOUR), DATE_SUB(NOW(), INTERVAL 3 HOUR), NULL),

('Sin acceso al portal de nómina',
 'Muestra error 401 al validar credenciales corporativas desde esta mañana.',
 'ACCESOS', 'CRITICA', 'ABIERTA', @user2_id, NULL,
 DATE_SUB(NOW(), INTERVAL 6 HOUR), DATE_SUB(NOW(), INTERVAL 6 HOUR), NULL),

('Solicitud de licencia para herramienta de diagramación',
 'Requerido para documentar flujos de procesos del trimestre actual.',
 'SOFTWARE', 'BAJA', 'ABIERTA', @user3_id, NULL,
 DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 1 DAY), NULL),

('Falla de audio en proyector de sala ejecutiva',
 'El cable HDMI transmite video pero no envía señal de audio al sistema de sonido.',
 'OTROS', 'MEDIA', 'ASIGNADA', @user4_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 18 HOUR), NULL),

('Error al exportar reportes a PDF en módulo contable',
 'La pantalla queda cargando indefinidamente al generar el cierre.',
 'SOFTWARE', 'ALTA', 'ASIGNADA', @user2_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 12 HOUR), NULL),

('Pantalla azul al conectar docking station USB-C',
 'Windows se reinicia con BSOD al conectar dos monitores externos al dock.',
 'HARDWARE', 'CRITICA', 'EN_PROCESO', @user1_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 3 DAY), DATE_SUB(NOW(), INTERVAL 4 HOUR), NULL),

('Restablecimiento de doble factor (MFA)',
 'Cambio de teléfono corporativo; requiere re-vincular aplicación autenticadora.',
 'ACCESOS', 'MEDIA', 'EN_PROCESO', @user3_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 2 DAY), DATE_SUB(NOW(), INTERVAL 5 HOUR), NULL),

('Sincronización lenta en cliente de correo',
 'Los correos entrantes tardan más de 20 minutos en reflejarse en escritorio.',
 'SOFTWARE', 'MEDIA', 'RESUELTA', @user4_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 3 DAY), DATE_SUB(NOW(), INTERVAL 66 HOUR), DATE_SUB(NOW(), INTERVAL 66 HOUR)),

('Cambio de patch cord dañado en puesto 14',
 'Conector RJ45 sin seguro provocaba desconexiones al mover el escritorio.',
 'REDES', 'BAJA', 'CERRADA', @user1_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 4 DAY), DATE_SUB(NOW(), INTERVAL 90 HOUR), DATE_SUB(NOW(), INTERVAL 93 HOUR)),

-- Tickets adicionales del mes pasado (para comparativa vs. período anterior)
('Actualización de BIOS en laptops de ventas',
 'Equipos presentan reinicios aleatorios en modo suspensión.',
 'HARDWARE', 'MEDIA', 'CERRADA', @user2_id, @tech1_id,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 2 DAY),
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 2 DAY) + INTERVAL 6 HOUR,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 2 DAY) + INTERVAL 5 HOUR),

('Bloqueo de cuenta en ERP corporativo',
 'Usuario excedió intentos de acceso tras cambio de clave.',
 'ACCESOS', 'ALTA', 'CERRADA', @user3_id, @tech2_id,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 5 DAY),
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 5 DAY) + INTERVAL 3 HOUR,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 5 DAY) + INTERVAL 2 HOUR),

('Lentitud en VPN desde sucursal norte',
 'Alta latencia al consultar reportes internos por túnel IPSec.',
 'REDES', 'ALTA', 'CERRADA', @user4_id, @tech3_id,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 9 DAY),
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 9 DAY) + INTERVAL 10 HOUR,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 9 DAY) + INTERVAL 9 HOUR),

('Error de permisos en módulo de inventarios',
 'No permite registrar devoluciones de bodega central.',
 'SOFTWARE', 'CRITICA', 'RESUELTA', @user1_id, @tech1_id,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 14 DAY),
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 14 DAY) + INTERVAL 4 HOUR,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 14 DAY) + INTERVAL 4 HOUR),

('Reemplazo de teclado inalámbrico en recepción',
 'Teclas numéricas sin respuesta por desgaste.',
 'HARDWARE', 'BAJA', 'CERRADA', @user2_id, @tech2_id,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 18 DAY),
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 18 DAY) + INTERVAL 7 HOUR,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 18 DAY) + INTERVAL 6 HOUR),

('Configuración de impresora de etiquetas en almacén',
 'Requiere ajuste de margen y driver Zebra en estación 3.',
 'OTROS', 'MEDIA', 'CERRADA', @user3_id, @tech3_id,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 22 DAY),
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 22 DAY) + INTERVAL 8 HOUR,
 DATE_ADD(DATE_SUB(DATE_FORMAT(CURDATE(), '%Y-%m-01'), INTERVAL 1 MONTH), INTERVAL 22 DAY) + INTERVAL 8 HOUR),

-- Tickets resueltos distribuidos en la semana actual (Lun-Dom) para la gráfica semanal
('Falla en lector biométrico de entrada principal',
 'El reloj marcador no sincroniza registros con el servidor de nómina.',
 'HARDWARE', 'ALTA', 'RESUELTA', @user1_id, @tech1_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 0 DAY) + INTERVAL 8 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 0 DAY) + INTERVAL 12 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 0 DAY) + INTERVAL 11 HOUR),

('Acceso denegado a carpeta compartida de proyectos',
 'Se perdió el grupo de seguridad tras migración de usuario.',
 'ACCESOS', 'MEDIA', 'CERRADA', @user2_id, @tech2_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 1 DAY) + INTERVAL 9 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 1 DAY) + INTERVAL 12 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 1 DAY) + INTERVAL 11 HOUR),

('Caída de servicio DNS interno en piso 3',
 'Equipos no resuelven nombres de aplicaciones locales.',
 'REDES', 'CRITICA', 'RESUELTA', @user3_id, @tech3_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 2 DAY) + INTERVAL 8 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 2 DAY) + INTERVAL 14 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 2 DAY) + INTERVAL 14 HOUR),

('Error de certificado en aplicación de facturación',
 'Navegador muestra advertencia de certificado caducado en intranet.',
 'SOFTWARE', 'ALTA', 'CERRADA', @user4_id, @tech1_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 3 DAY) + INTERVAL 10 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 3 DAY) + INTERVAL 14 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 3 DAY) + INTERVAL 13 HOUR),

('Configuración de correo en nuevo dispositivo móvil',
 'Sincronización de calendario y firma corporativa.',
 'OTROS', 'BAJA', 'RESUELTA', @user1_id, @tech2_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 4 DAY) + INTERVAL 9 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 4 DAY) + INTERVAL 11 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 4 DAY) + INTERVAL 11 HOUR),

('Revisión de switch en sala de servidores',
 'Puerto 12 mostraba pérdida de paquetes intermitente.',
 'REDES', 'MEDIA', 'CERRADA', @user2_id, @tech3_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 5 DAY) + INTERVAL 9 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 5 DAY) + INTERVAL 14 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 5 DAY) + INTERVAL 14 HOUR),

('Mantenimiento urgente de servidor de respaldos',
 'Validación de tareas programadas y espacio en disco.',
 'SOFTWARE', 'ALTA', 'RESUELTA', @user3_id, @tech1_id,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 6 DAY) + INTERVAL 10 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 6 DAY) + INTERVAL 13 HOUR,
 DATE_ADD(DATE_SUB(CURDATE(), INTERVAL WEEKDAY(CURDATE()) DAY), INTERVAL 6 DAY) + INTERVAL 13 HOUR),

-- Tickets activos adicionales del mes actual para variedad en KPIs
('Solicitud de acceso VPN para trabajo remoto',
 'Colaborador de auditoría requiere credenciales VPN temporales.',
 'ACCESOS', 'MEDIA', 'ABIERTA', @user4_id, NULL,
 DATE_SUB(NOW(), INTERVAL 10 HOUR), DATE_SUB(NOW(), INTERVAL 10 HOUR), NULL),

('Monitor parpadea al encender en estación 8',
 'Posible falla en cable DisplayPort o fuente interna del monitor.',
 'HARDWARE', 'BAJA', 'ABIERTA', @user2_id, NULL,
 DATE_SUB(NOW(), INTERVAL 6 HOUR), DATE_SUB(NOW(), INTERVAL 6 HOUR), NULL),

('Actualización de cliente ERP en contabilidad',
 'Requiere instalar parche 4.2 para nuevo formato fiscal.',
 'SOFTWARE', 'ALTA', 'ASIGNADA', @user1_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 8 HOUR), NULL),

('Revisión de puntos de acceso Wi-Fi en piso 4',
 'Señal débil en sala de capacitación durante reuniones.',
 'REDES', 'MEDIA', 'EN_PROCESO', @user3_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 1 DAY), DATE_SUB(NOW(), INTERVAL 2 HOUR), NULL),

-- Tickets con SLA vencido para pruebas de alertas y /api/tickets/vencidos
('Falla crítica en servidor de correo corporativo',
 'El servicio SMTP dejó de responder para todas las sucursales.',
 'REDES', 'CRITICA', 'EN_PROCESO', @user1_id, @tech1_id,
 DATE_SUB(NOW(), INTERVAL 7 HOUR), DATE_SUB(NOW(), INTERVAL 5 HOUR), NULL),

('Bloqueo masivo de sesiones en portal de clientes',
 'Usuarios externos reciben error 503 tras iniciar sesión.',
 'ACCESOS', 'ALTA', 'ASIGNADA', @user2_id, @tech2_id,
 DATE_SUB(NOW(), INTERVAL 14 HOUR), DATE_SUB(NOW(), INTERVAL 10 HOUR), NULL),

('Error al timbrar facturas electrónicas',
 'El conector fiscal devuelve timeout al generar comprobantes.',
 'SOFTWARE', 'MEDIA', 'ABIERTA', @user3_id, NULL,
 DATE_SUB(NOW(), INTERVAL 32 HOUR), DATE_SUB(NOW(), INTERVAL 32 HOUR), NULL),

('Solicitud de cambio de monitor con píxeles muertos',
 'Pantalla secundaria presenta línea vertical fija en recepción.',
 'HARDWARE', 'BAJA', 'ASIGNADA', @user4_id, @tech3_id,
 DATE_SUB(NOW(), INTERVAL 60 HOUR), DATE_SUB(NOW(), INTERVAL 40 HOUR), NULL);

-- Calcular fecha_limite_resolucion SLA según prioridad para los tickets semilla
UPDATE tickets
SET fecha_limite_resolucion = CASE prioridad
    WHEN 'CRITICA' THEN DATE_ADD(fecha_creacion, INTERVAL 4 HOUR)
    WHEN 'ALTA'    THEN DATE_ADD(fecha_creacion, INTERVAL 8 HOUR)
    WHEN 'MEDIA'   THEN DATE_ADD(fecha_creacion, INTERVAL 24 HOUR)
    WHEN 'BAJA'    THEN DATE_ADD(fecha_creacion, INTERVAL 48 HOUR)
END
WHERE id > 0 AND fecha_limite_resolucion IS NULL;

SELECT @tk_asig := id FROM tickets WHERE titulo = 'Falla de audio en proyector de sala ejecutiva' ORDER BY id DESC LIMIT 1;
SELECT @tk_proc := id FROM tickets WHERE titulo = 'Pantalla azul al conectar docking station USB-C' ORDER BY id DESC LIMIT 1;
SELECT @tk_res  := id FROM tickets WHERE titulo = 'Sincronización lenta en cliente de correo' ORDER BY id DESC LIMIT 1;
SELECT @tk_cerr := id FROM tickets WHERE titulo = 'Cambio de patch cord dañado en puesto 14' ORDER BY id DESC LIMIT 1;

-- Historial de cambios
INSERT INTO historial_cambios (estado_anterior, estado_nuevo, ticket_id, usuario_id, fecha_cambio) VALUES
('ABIERTA',    'ASIGNADA',   @tk_asig, @admin_id, DATE_SUB(NOW(), INTERVAL 18 HOUR)),
('ABIERTA',    'ASIGNADA',   @tk_proc, @admin_id, DATE_SUB(NOW(), INTERVAL 2 DAY)),
('ASIGNADA',   'EN_PROCESO', @tk_proc, @tech1_id, DATE_SUB(NOW(), INTERVAL 4 HOUR)),
('ABIERTA',    'ASIGNADA',   @tk_res,  @admin_id, DATE_SUB(NOW(), INTERVAL 70 HOUR)),
('ASIGNADA',   'EN_PROCESO', @tk_res,  @tech2_id, DATE_SUB(NOW(), INTERVAL 68 HOUR)),
('EN_PROCESO', 'RESUELTA',   @tk_res,  @tech2_id, DATE_SUB(NOW(), INTERVAL 66 HOUR)),
('ABIERTA',    'ASIGNADA',   @tk_cerr, @admin_id, DATE_SUB(NOW(), INTERVAL 95 HOUR)),
('ASIGNADA',   'EN_PROCESO', @tk_cerr, @tech3_id, DATE_SUB(NOW(), INTERVAL 94 HOUR)),
('EN_PROCESO', 'RESUELTA',   @tk_cerr, @tech3_id, DATE_SUB(NOW(), INTERVAL 93 HOUR)),
('RESUELTA',   'CERRADA',    @tk_cerr, @user1_id, DATE_SUB(NOW(), INTERVAL 90 HOUR));

-- Comentarios
INSERT INTO comentarios (contenido, ticket_id, usuario_id, fecha_creacion) VALUES
('Revisando configuración de salida HDMI y adaptador de audio en sala ejecutiva.', @tk_asig, @tech1_id, DATE_SUB(NOW(), INTERVAL 16 HOUR)),
('Ocurre únicamente cuando conecto el segundo monitor al puerto Thunderbolt.', @tk_proc, @user1_id, DATE_SUB(NOW(), INTERVAL 2 DAY)),
('Asignado con prioridad crítica para atención inmediata.', @tk_proc, @admin_id, DATE_SUB(NOW(), INTERVAL 1 DAY)),
('Actualizando firmware del dock y controladores gráficos de Intel.', @tk_proc, @tech1_id, DATE_SUB(NOW(), INTERVAL 3 HOUR)),
('Se reconstruyó el perfil local de correo y volvió a sincronizar en tiempo real.', @tk_res, @tech2_id, DATE_SUB(NOW(), INTERVAL 66 HOUR)),
('Confirmado, ya funciona estable sin desconexiones.', @tk_cerr, @user1_id, DATE_SUB(NOW(), INTERVAL 90 HOUR));

-- Bitácora de auditoría
INSERT INTO bitacora_auditoria (accion, tipo_entidad, entidad_id, detalles, usuario_id, fecha_registro) VALUES
('USER_CREATED',      'USER',   @tech3_id, 'Usuario creado por administrador: lesli.tech@technova.com (rol: TECHNICIAN)', @admin_id, DATE_SUB(NOW(), INTERVAL 120 DAY)),
('USER_ROLE_UPDATED', 'USER',   @tech2_id, 'Cambio de rol para carlos.tech@technova.com: USER -> TECHNICIAN',             @admin_id, DATE_SUB(NOW(), INTERVAL 95 DAY)),
('USER_DEACTIVATED',  'USER',   @tech4_id, 'Cambio de estado para elena.inactiva@technova.com: true -> false',            @admin_id, DATE_SUB(NOW(), INTERVAL 30 DAY)),
('TICKET_ASIGNADO',   'TICKET', @tk_asig,  'Ticket asignado al técnico Tecnico Flusso',                                   @admin_id, DATE_SUB(NOW(), INTERVAL 18 HOUR)),
('TICKET_ASIGNADO',   'TICKET', @tk_proc,  'Ticket asignado al técnico Tecnico Flusso',                                   @admin_id, DATE_SUB(NOW(), INTERVAL 2 DAY));