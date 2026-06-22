package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Libro;
import com.uce.edu.ec.domain.repository.LibroRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.*;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class LibroRepositoryImpl implements LibroRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearLibro(Libro libro) {
        this.em.persist(libro);    
    }

    @Override
    public Libro buscarLibro(Integer id) {
       return this.em.find(Libro.class, id);
    }

}
