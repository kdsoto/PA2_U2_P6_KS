package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Libro;

public interface LibroRepository {
    void crearLibro(Libro libro);

    Libro buscarLibro(Integer id);
}
