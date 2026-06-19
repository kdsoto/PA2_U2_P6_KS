package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Autor;

public interface AutorRepository {

    void crearAutor(Autor autor);

    void actualizarAutor(Autor autor);

    void eliminarAutor(Integer id);

    Autor buscarAutor(Integer id);
}
