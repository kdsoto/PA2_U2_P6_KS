package com.uce.edu.ec;

import java.time.LocalDate;

import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.application.service.ProfesorService;
import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.model.Profesor;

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
        private EstudianteService estudianteService;

        @Inject
        private ProfesorService profesorService;

        @Override
        public int run(String... args) throws Exception {

            System.out.println("Coneccion a la base de datos");

            Profesor profesor = new Profesor();
            profesor.setNombre("Juan");
            profesor.setApellido("Perez");
            profesor.setEspecialidad("Matematicas");
            profesor.setFechaNacimiento(LocalDate.of(1980, 1, 1));
            profesor.setMateria("Algebra");
            profesor.setEmail("juan.perez@uce.edu.ec");
            // this.profesorService.guardar(profesor);

            Profesor profesor2 = new Profesor();
            profesor2.setNombre("Maria");
            profesor2.setApellido("Gomez");
            profesor2.setEspecialidad("Fisica");
            profesor2.setFechaNacimiento(LocalDate.of(1985, 5, 15));
            profesor2.setMateria("Mecanica");
            profesor2.setEmail("maria.gomez@uce.edu.ec");
            // this.profesorService.guardar(profesor2);

            Profesor profesor3 = new Profesor();
            profesor3.setNombre("Carlos");
            profesor3.setApellido("Lopez");
            profesor3.setEspecialidad("Ingenieria de Software");
            profesor3.setFechaNacimiento(LocalDate.of(1975, 10, 30));
            profesor3.setMateria("Programacion II");
            profesor3.setEmail("carlos.lopez@uce.edu.ec");
            // this.profesorService.guardar(profesor3);

            Profesor profesor4 = new Profesor();
            profesor4.setNombre("Ana");
            profesor4.setApellido("Martinez");
            profesor4.setEspecialidad("Biologia");
            profesor4.setFechaNacimiento(LocalDate.of(1990, 3, 20));
            profesor4.setMateria("Biologia");
            profesor4.setEmail("ana.martinez@uce.edu.ec");
            // this.profesorService.guardar(profesor4);

            // Encontrar profesor por email
            Profesor profesorEncontrado = this.profesorService.buscarPorEmail("carlos.lopez@uce.edu.ec");

            if (profesorEncontrado != null) {

                System.out.println("Profesor encontrado");
                System.out.println("Nombre: " + profesorEncontrado.getNombre());
                System.out.println("Apellido: " + profesorEncontrado.getApellido());

            } else {

                System.out.println("Profesor no encontrado");
            }

            // Encontrar profesores por materia
            this.profesorService.buscarPorMateria("Algebra")
                    .forEach(prof -> {

                        System.out.println("----------------");
                        System.out.println("Nombre: " + prof.getNombre());
                        System.out.println("Materia: " + prof.getMateria());

                    });

            return 0;
        }

    }

}
