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
            
            Estudiante estudiante1 = new Estudiante();
            estudiante1.setNombre("Dylan");
            estudiante1.setApellido("Maldonado");
            estudiante1.setGenero("Masculino");
            estudiante1.setFechaNacimiento(LocalDate.of(2000, 5, 15));
            estudiante1.setCedula("1724385495");
            this.estudianteService.guardar(estudiante1);

            System.out.println("Listar estudiantes");
            this.estudianteService.listarTodos().forEach(System.out::println);
            System.out.println("Listar por nombre");
            this.estudianteService.buscarPorNombre("Dylan").forEach(System.out::println);
            System.out.println("Listar por cédula");
            System.out.println(this.estudianteService.buscarPorCedula("1724385495"));
            return 0;
        }

    }

}
