package com.uce.edu.ec.application.service;

import java.util.List;

import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.model.Materia;
import com.uce.edu.ec.domain.repository.AlumnoRepsitory;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AlumnoService {

    @Inject
    private AlumnoRepsitory alumnoRepsitory;

    public void insertarAlumno(Alumno alumno) {
        this.alumnoRepsitory.insertarAlumno(alumno);
    }

    public void insertarAlumnos(List<Alumno> alumnos) {
        for (Alumno alumno : alumnos) {
            this.alumnoRepsitory.insertarAlumno(alumno);
        }
    }

    public Alumno buscarAlumnoPorId(Integer id) {
        return this.alumnoRepsitory.buscarAlumnoPorId(id);
    }
}
