BEGIN READ ONLY;
SELECT current_database(), current_setting('server_version');
SELECT table_name FROM information_schema.tables
WHERE table_schema='public' AND table_type='BASE TABLE' ORDER BY table_name;
SELECT conrelid::regclass AS tabla, pg_get_constraintdef(oid) AS relacion
FROM pg_constraint WHERE connamespace='public'::regnamespace AND contype='f';
SELECT 'propietario' AS tabla,count(*) FROM propietario
UNION ALL SELECT 'mascota',count(*) FROM mascota
UNION ALL SELECT 'servicio',count(*) FROM servicio
UNION ALL SELECT 'usuario',count(*) FROM usuario
UNION ALL SELECT 'producto',count(*) FROM producto
UNION ALL SELECT 'cita',count(*) FROM cita;
COMMIT;
