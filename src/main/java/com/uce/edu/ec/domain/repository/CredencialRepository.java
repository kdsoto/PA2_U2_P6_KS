package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Credencial;
import com.uce.edu.ec.domain.model.Profesor;

public interface CredencialRepository {

    void crearProfesor(Profesor profesor);

    void create(Credencial credencial);

    Credencial read(Integer id);

    void update(Credencial credencial);

    void delete(Integer id);
}
