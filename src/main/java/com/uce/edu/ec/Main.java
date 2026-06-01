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

            //Buscar por nombre Native
            System.out.println("Buscar por nombre Native:");
            profesorService.buscarNombreNative("Carlos").forEach(System.out::println);
            
            return 0;
        }

    }

}
