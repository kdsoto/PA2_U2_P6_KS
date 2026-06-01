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

            // Busca por especialidad
            System.out.println("Profesores con especialidad en Matemáticas:");
            profesorService.buscarPorEspecialidad("Matemáticas").forEach(System.out::println);

            // Busca por apellido
            System.out.println("Profesores con apellido 'García':");
            profesorService.buscarPorApellido("García").forEach(System.out::println);

            // Busca profesores mayores de 28 años
            System.out.println("Profesores mayores de 28 años:");
            profesorService.buscarMayores28().forEach(System.out::println);

            // Cuenta el número total de profesores            Long totalProfesores = profesorService.contarProfesores();
            System.out.println("Número total de profesores: " + profesorService.contarProfesores());
            return 0;
        }

    }

}
