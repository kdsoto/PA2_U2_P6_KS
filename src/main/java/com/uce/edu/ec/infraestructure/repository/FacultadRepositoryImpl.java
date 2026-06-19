package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Facultad;
import com.uce.edu.ec.domain.repository.FacultadRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class FacultadRepositoryImpl implements FacultadRepository {

    @Inject
    private EntityManager em;
    @Override
    public void guardar(Facultad facultad) {
        this.em.persist(facultad);
    }

    @Override
    public Facultad buscarPorId(Integer id) {
        return this.em.find(Facultad.class, id);
    }


    @Override
    public void actualizar(Facultad facultad) {
        this.em.merge(facultad);
    }

    @Override
    public void eliminar(Integer id) {
        this.em.remove(this.em.find(Facultad.class, id));
    }

}
