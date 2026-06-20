package com.uce.edu.ec.infraestructure.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.repository.AlumnoRepsitory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AlumnoRespositoryImpl implements AlumnoRepsitory{

    @Inject
    private EntityManager em;

    @Override
    public void insertarAlumno(Alumno alumno) {
        this.em.persist(alumno);
    }

    @Override
    public Alumno buscarAlumnoPorId(Integer id) {
        return this.em.find(Alumno.class, id);
    }
    
     
}
