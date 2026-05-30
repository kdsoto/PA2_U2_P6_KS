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

            System.out.println("Buscar por genero");
            this.estudianteService.buscarPorGenero("Masculino").forEach(System.out::println);

            System.out.println("Buscar por genero con TypedQuery");
            this.estudianteService.buscarPorGeneroTyped("Masculino").forEach(System.out::println);

            System.out.println("Buscar por rango de fecha");
            this.estudianteService.buscarPorRangoFecha(LocalDate.of(1999, 11, 17), LocalDate.of(2023, 12, 31)).forEach(System.out::println);
            
            System.out.println("Contar estudiantes: "+this.estudianteService.contarEstudiantes());
            
            return 0;
        }

    }

}
