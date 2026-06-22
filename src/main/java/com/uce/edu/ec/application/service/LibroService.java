package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Libro;
import com.uce.edu.ec.domain.repository.LibroRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class LibroService {
    @Inject
    private LibroRepository libroRepository;

    public void crearLibro(Libro libro) {
        this.libroRepository.crearLibro(libro);
    }

    public Libro buscarLibro(Integer id) {
        return this.libroRepository.buscarLibro(id);
    }

}
