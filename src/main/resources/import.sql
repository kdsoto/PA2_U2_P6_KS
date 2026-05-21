INSERT INTO estudiante(
    est_id,
    est_nombre,
    est_apellido,
    est_genero,
    est_fecha_nacimiento
)
SELECT
    nextval('seq_estudiante'),
    'Kevin',
    'Tene',
    'Masculino',
    '1999-12-17'
WHERE NOT EXISTS (
    SELECT 1 FROM estudiante WHERE est_nombre = 'Kevin' AND est_apellido = 'Tene'
);