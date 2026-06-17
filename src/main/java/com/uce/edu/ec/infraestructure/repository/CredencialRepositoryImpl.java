package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Credencial;
import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.CredencialRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CredencialRepositoryImpl implements CredencialRepository {

    @Inject
    private EntityManager em;

    @Override
    public void create(Credencial credencial) {
        this.em.persist(credencial);
    }

    @Override
    public Credencial read(Integer id) {
        return this.em.find(Credencial.class, id);

    }

    @Override
    public void update(Credencial credencial) {
        this.em.merge(credencial);
    }

    @Override
    public void delete(Integer id) {
        Credencial credencial = this.em.find(Credencial.class, id);
        if (credencial != null) {
            this.em.remove(credencial);
        }
    }

    @Override
    public void crearProfesor(Profesor profesor) {
        this.em.persist(profesor);
    }

}
