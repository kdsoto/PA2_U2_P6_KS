package com.uce.edu.ec.infraestructure.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ProfesorRepositoryImpl implements ProfesorRepository {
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

    @Override
    public java.util.List<Profesor> findAll() {
        return this.em.createQuery("SELECT p FROM Profesor p", Profesor.class).getResultList();
    }

    @Override
    public java.util.List<Profesor> findByNombre(String nombre) {
        return this.em.createQuery("SELECT p FROM Profesor p WHERE p.nombre = :nombre", Profesor.class)
                .setParameter("nombre", nombre)
                .getResultList();
    }

    @Override
    public Profesor findByEmail(String email) {

        try {

            return this.em.createQuery(
                    "SELECT p FROM Profesor p WHERE LOWER(p.email) = LOWER(:email)",
                    Profesor.class)
                    .setParameter("email", email)
                    .getSingleResult();

        } catch (jakarta.persistence.NoResultException e) {

            return null;
        }
    }

    @Override
    public List<Profesor> findByMateria(String materia) {

        return this.em.createQuery(
                "SELECT p FROM Profesor p WHERE LOWER(p.materia) = LOWER(:materia)",
                Profesor.class)
                .setParameter("materia", materia)
                .getResultList();
    }
}
