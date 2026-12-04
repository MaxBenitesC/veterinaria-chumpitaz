BEGIN;
-- Servicios que se muestran en el formulario de citas.
INSERT INTO servicio (nombre, descripcion, duracion, activo) VALUES
 ('Consulta Médica General','Consulta veterinaria general.',30,TRUE),
 ('Vacunación y Desparasitación','Vacunacion y desparasitacion.',30,TRUE),
 ('Evaluación Quirúrgica / Esterilización','Solicitud de evaluacion quirurgica.',30,TRUE),
 ('Ecografía / Rayos X / Análisis de Laboratorio','Solicitud de diagnostico veterinario.',30,TRUE),
 ('Profilaxis Dental y Odontología','Solicitud de odontologia veterinaria.',30,TRUE),
 ('Grooming & Baño Medicado','Solicitud de grooming y bano medicado.',30,TRUE),
 ('Urgencia Médica Inmediata','Solicitud prioritaria, sujeta a coordinacion.',30,TRUE)
ON CONFLICT (nombre) DO NOTHING;
-- Usuario de recepcion. No tiene clave, por eso no puede iniciar sesion.
INSERT INTO usuario (nombre, correo, password_hash, rol)
VALUES ('Recepcion de demostracion','recepcion@example.invalid',NULL,'ADMIN')
ON CONFLICT (correo) DO NOTHING;
-- Administrador para el login. La clave se guarda cifrada con BCrypt.
INSERT INTO usuario (nombre, correo, password_hash, rol)
VALUES ('Administrador General','admin@veterinariachumpitaz.com',
        '$2a$10$qOv5BIREzaWm5s6LnMDAJebbDBuw9MuaaXsoLa8WqBdGIzS3YgQn.','ADMIN')
ON CONFLICT (correo) DO UPDATE SET password_hash = EXCLUDED.password_hash;
COMMIT;
