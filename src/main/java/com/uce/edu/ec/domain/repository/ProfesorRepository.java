package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Profesor;

public interface ProfesorRepository {
    void create(Profesor profesor);

    Profesor read(Integer id);

    void update(Profesor profesor);

    void delete(Integer id);
}
