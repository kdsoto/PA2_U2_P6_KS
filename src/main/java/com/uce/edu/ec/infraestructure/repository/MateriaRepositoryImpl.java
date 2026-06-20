package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Materia;
import com.uce.edu.ec.domain.repository.MateriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaRepositoryImpl implements MateriaRepository {

    @Inject
    private EntityManager em;
    @Override
    public void insertarMateria(com.uce.edu.ec.domain.model.Materia materia) {
        this.em.persist(materia);
    }
    @Override
    public Materia buscarMateriaPorId(Integer id) {
        return this.em.find(Materia.class, id);
    }

}
