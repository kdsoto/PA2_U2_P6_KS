INSERT INTO estudiante(
    est_id,
    est_nombre,
    est_apellido,
    est_genero,
    est_fecha_nacimiento
)
VALUES(
    nextval('seq_estudiante'),
    'Kevin',
    'Tene',
    'Masculino',
    '1999-12-17'
);