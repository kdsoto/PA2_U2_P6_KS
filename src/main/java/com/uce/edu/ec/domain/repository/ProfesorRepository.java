package com.uce.edu.ec.domain.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Profesor;

public interface ProfesorRepository {
    void create(Profesor profesor);

    Profesor read(Integer id);

    void update(Profesor profesor);

    void delete(Integer id);

    List<Profesor> findAll();

    List<Profesor> findByNombre(String nombre);

    Profesor findByEmail(String email);

    List<Profesor> findByMateria(String materia);

}
