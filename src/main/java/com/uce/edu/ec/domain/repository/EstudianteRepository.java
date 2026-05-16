package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository {
    //Implementar los métodos necesarios para realizar operaciones CRUD (Crear, Leer, Actualizar, Eliminar) en la entidad Estudiante
    void create(Estudiante estudiante);
    Estudiante read(Integer id);
    void update(Estudiante estudiante);
    void delete(Integer id);
}
