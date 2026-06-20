package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Materia;

public interface MateriaRepository {

    void insertarMateria(Materia materia);

    Materia buscarMateriaPorId(Integer id);

}
