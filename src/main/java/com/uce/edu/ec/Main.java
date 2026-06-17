package com.uce.edu.ec;

import java.time.LocalDateTime;

import com.uce.edu.ec.application.service.CiudadanoService;
import com.uce.edu.ec.application.service.CredencialService;
import com.uce.edu.ec.application.service.ProfesorService;
import com.uce.edu.ec.domain.model.Ciudadano;
import com.uce.edu.ec.domain.model.Credencial;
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
        private CiudadanoService ciudadanoService;

        @Inject
        private ProfesorService profesorService;

        @Inject
        private CredencialService credencialService;

        @Override
        public int run(String... args) throws Exception {

            Profesor profesor = new Profesor();
            profesor.setNombre("Maicol");
            profesor.setApellido("Sanchez");
            this.credencialService.crearProfesor(profesor);



            return 0;
        }

    }

}
