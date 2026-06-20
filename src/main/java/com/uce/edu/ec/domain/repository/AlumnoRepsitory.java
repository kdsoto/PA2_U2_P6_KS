package com.uce.edu.ec.domain.repository;

import java.util.List;

import com.uce.edu.ec.domain.model.Alumno;

public interface AlumnoRepsitory {

     void insertarAlumno(Alumno alumno);

     Alumno buscarAlumnoPorId(Integer id);

}
