package com.uce.edu.ec;

import java.time.LocalDate;
import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.application.service.ProfesorService;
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

            // Find all estudiantes
            System.out.println("Find all estudiantes");
            this.estudianteService.listarTodos().forEach(System.out::println);
            // Find all estudiantes Criterial API
            System.out.println("Find all estudiantes Criterial API");
            this.estudianteService.findAllCriteria().forEach(System.out::println);
            
            // Find estudiantes por nombre 
            System.out.println("Find estudiantes por nombre using Criteria API");
            this.estudianteService.findByNombreCriterial("Juan").forEach(System.out::println);

            // Find estudiantes por nombre y apellido
            // Nombre y apellido
            System.out.println("Find estudiantes por nombre y apellido usando Criteria API - Nombre y Apellido");
            this.estudianteService.findByNombreApellidoCriterial("Maria", "Perez").forEach(System.out::println);
            // Nombre null
            System.out.println("Find estudiantes por nombre y apellido usando Criteria API - Nombre null");
            this.estudianteService.findByNombreApellidoCriterial(null, "Perez").forEach(System.out::println);
            // Apellido null
            System.out.println("Find estudiantes por nombre y apellido usando Criteria API - Apellido null");
            this.estudianteService.findByNombreApellidoCriterial("Maria", null).forEach(System.out::println);
            // Nombre y apellido null
            System.out.println("Find estudiantes por nombre y apellido usando Criteria API - Nombre y Apellido null");
            this.estudianteService.findByNombreApellidoCriterial(null, null).forEach(System.out::println);
            return 0;
        }

    }

}
