package com.uce.edu.ec;

import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.application.service.AlumnoService;
import com.uce.edu.ec.application.service.MateriaService;
import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.model.Materia;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private AlumnoService alumnoService;

        @Inject
        private MateriaService materiaService;

        @Override
        public int run(String... args) throws Exception {
            /*Alumno al1= new Alumno();
            al1.setNombre("Juan Perez");

            Alumno al2= new Alumno();
            al2.setNombre("Maria Gomez");

            Materia m1 = new Materia();
            m1.setNombre("Matematica");
            m1.setNumeroCreditos(4);

            Materia m2 = new Materia();
            m2.setNombre("Programacion Avanzada II");
            m2.setNumeroCreditos(5);

            Materia m3 = new Materia();
            m3.setNombre("Base de Datos");
            m3.setNumeroCreditos(3);

            List<Materia> materiasAlumno1 = List.of(m1, m2);
            al1.setMaterias(materiasAlumno1);

            List<Materia> materiasAlumno2 = List.of(m2, m3);
            al2.setMaterias(materiasAlumno2);

            this.alumnoService.insertarAlumnos(List.of(al1, al2));
            this.alumnoService.imprimirAlumnosConMaterias();*/

            Materia mat = this.materiaService.buscarMateria(101);

            mat.getAlumnos().forEach(System.out::println);

            Alumno alu = this.alumnoService.buscarAlumnoPorId(51);

            alu.getMaterias().forEach(System.out::println);

            return 0;
        }
    }
}