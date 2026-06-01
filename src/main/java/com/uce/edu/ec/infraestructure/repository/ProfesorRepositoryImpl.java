package com.uce.edu.ec.infraestructure.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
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

    @Override
    public List<Profesor> findByEspecialidad(String especialidad) {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.findByEspecialidad", Profesor.class);
        myQuery.setParameter("especialidad", especialidad);
        return myQuery.getResultList();
    }

    @Override
    public List<Profesor> findByApellido(String apellido) {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.findByApellido", Profesor.class);
        myQuery.setParameter("apellido", apellido);
        return myQuery.getResultList();
    }

    @Override
    public List<Profesor> buscarMayores28() {
        TypedQuery<Profesor> myQuery = this.em.createNamedQuery("Profesor.buscarMayores28", Profesor.class);
        // Calcular la fecha límite para profesores mayores de 28 años
        java.time.LocalDate fechaLimite = java.time.LocalDate.now().minusYears(28);
        myQuery.setParameter("fechaLimite", fechaLimite);
        return myQuery.getResultList();
    }

    @Override
    public Long contar() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Profesor.contar", Long.class);
        return myQuery.getSingleResult();
    }

    @Override
    @SuppressWarnings("unchecked")
    public List<Profesor> buscarNombreNative(String nombre) {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM profesor WHERE LOWER(pro_nombre) = LOWER(:nombre)", Profesor.class);
        myQuery.setParameter("nombre", nombre);
        return myQuery.getResultList();
    }
}

