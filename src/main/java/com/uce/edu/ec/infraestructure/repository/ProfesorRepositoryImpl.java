package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository{
    @Inject
    private EntityManager em;

    @Override
    public void create(Profesor profesor) {
        this.em.persist(profesor);
    }

    @Override
    public Profesor read(Integer id) {
        return this.em.find(Profesor.class, id);
    }

    @Override
    public void update(Profesor profesor) {
        this.em.merge(profesor);
    }

    @Override
    public void delete(Integer id) {

        Profesor profesor = this.read(id);

        if (profesor != null) {
            this.em.remove(profesor);
        }
    }
}
