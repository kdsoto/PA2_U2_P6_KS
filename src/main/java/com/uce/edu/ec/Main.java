package com.uce.edu.ec;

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
            Estudiante estudiante1 = new Estudiante();
            estudiante1.setNombre("Dylan");
            estudiante1.setApellido("Soto");
            estudiante1.setGenero("Masculino");
            estudiante1.setFechaNacimiento(java.time.LocalDate.of(1999,12,17));
           // this.estudianteService.guardar(estudiante1);

            Estudiante estudiante2 = new Estudiante();
            estudiante2.setNombre("Maria");
            estudiante2.setApellido("Perez");
            estudiante2.setGenero("Femenino");
            estudiante2.setFechaNacimiento(java.time.LocalDate.of(2000,5,10));
            //this.estudianteService.guardar(estudiante2);

            Estudiante estudiante3 = new Estudiante();
            estudiante3.setNombre("Juan");
            estudiante3.setApellido("Gomez");
            estudiante3.setGenero("Masculino");
            estudiante3.setFechaNacimiento(java.time.LocalDate.of(1998,8,20)); 
            //this.estudianteService.guardar(estudiante3);

            Profesor profesor = new Profesor();

            profesor.setNombre("Marcos");
            profesor.setApellido("Gutierrez");
            profesor.setEspecialidad("Programación");
            profesor.setFechaNacimiento(java.time.LocalDate.of(1980, 5, 10));
            this.profesorService.guardar(profesor);

            Profesor profesor2 = new Profesor();
            profesor2.setNombre("Laura");
            profesor2.setApellido("Lopez");
            profesor2.setEspecialidad("Matemáticas");
            profesor2.setFechaNacimiento(java.time.LocalDate.of(1985, 3, 15));
            this.profesorService.guardar(profesor2);

            Profesor profesor3 = new Profesor();
            profesor3.setNombre("Carlos");
            profesor3.setApellido("Martinez");
            profesor3.setEspecialidad("Física");
            profesor3.setFechaNacimiento(java.time.LocalDate.of(1975, 7, 20));
            this.profesorService.guardar(profesor3);

            // Buscar un profesor por su ID
            System.out.println("Profesor encontrado: " + this.profesorService.buscarPorId(2).getNombre());
            
            // Actualizar un profesor
            Profesor profesorActualizar = this.profesorService.buscarPorId(2);
            profesorActualizar.setApellido("Gutierrez Act");
            this.profesorService.actualizar(profesorActualizar);

            // Eliminar un profesor por su ID
            System.out.println();
            this.profesorService.eliminar(3);


            return 0;
        }

    }

}
