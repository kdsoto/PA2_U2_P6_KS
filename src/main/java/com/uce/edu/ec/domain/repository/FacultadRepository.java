package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Facultad;

public interface FacultadRepository {

    void guardar(Facultad facultad);

    Facultad buscarPorId(Integer id);

    void actualizar(Facultad facultad);

    void eliminar(Integer id);
}
