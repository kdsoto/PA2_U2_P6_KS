package com.uce.edu.ec;

import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.application.service.FacultadService;
import com.uce.edu.ec.domain.model.Carrera;
import com.uce.edu.ec.domain.model.Facultad;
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
        private FacultadService facultadService;
        @Override
        public int run(String... args) throws Exception {

            Facultad fac1 = new Facultad();
            fac1.setNombre("Facultad de Informatica");
            fac1.setDecano("Dr. Juan Perez");

            Facultad fac2 = new Facultad();
            fac2.setNombre("Facultad de Medicina");
            fac2.setDecano("Dra. Maria Gomez");

           Carrera car1 = new Carrera();
            car1.setNombre("Ingenieria en Informatica");
            car1.setDuracion(5);
            car1.setFacultad(fac1);

            Carrera car2 = new Carrera();
            car2.setNombre("Medicina");
            car2.setDuracion(6);
            car2.setFacultad(fac2);

            List<Carrera> carrerasFac1 = new ArrayList<>();
            carrerasFac1.add(car1);
            fac1.setCarreras(carrerasFac1);

            List<Carrera> carrerasFac2 = new ArrayList<>();
            carrerasFac2.add(car2);
            fac2.setCarreras(carrerasFac2);

            this.facultadService.crearFacultad(fac1);
            this.facultadService.crearFacultad(fac2);

            return 0;
        }

    }

}
