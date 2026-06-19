package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Autor;
import com.uce.edu.ec.domain.repository.AutorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class AutorRepositoryImpl implements AutorRepository {

    @Inject
    private EntityManager em;
    @Override
    public void crearAutor(Autor autor) {
        this.em.persist(autor);
    }

    @Override
    public void actualizarAutor(Autor autor) {
        this.em.merge(autor);
    }

    @Override
    public void eliminarAutor(Integer id) {
       this.em.remove(this.buscarAutor(id));
    }

    @Override
    public Autor buscarAutor(Integer id) {
        return this.em.find(Autor.class, id);
    }
}
