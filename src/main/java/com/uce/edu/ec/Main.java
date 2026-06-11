package com.uce.edu.ec;

import java.time.LocalDateTime;

import com.uce.edu.ec.application.service.CiudadanoService;
import com.uce.edu.ec.domain.model.Ciudadano;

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
        @Override
        public int run(String... args) throws Exception {

        Ciudadano ciud1 = new Ciudadano();
        ciud1.setCedula("1723456789");
        ciud1.setNombre("Juan");
        ciud1.setApellido("Perez");
        ciud1.setFechaIngreso(LocalDateTime.of(2026,01,05,5,26));
        this.ciudadanoService.crearCiudadano(ciud1);

        Ciudadano ciud2 = new Ciudadano();
        ciud2.setCedula("1723456780");
        ciud2.setNombre("Maria");
        ciud2.setApellido("Gomez");
        ciud2.setFechaIngreso(LocalDateTime.of(2026,01,05,5,26));
        this.ciudadanoService.crearCiudadano(ciud2);

        return 0;
        }

    }

}
