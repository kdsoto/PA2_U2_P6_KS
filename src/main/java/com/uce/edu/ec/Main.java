package com.uce.edu.ec;

import com.uce.edu.ec.application.service.EstudianteService;
import com.uce.edu.ec.domain.model.Estudiante;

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
            this.estudianteService.guardar(estudiante3);

            // Buscar un estudiante por su ID
            System.out.println("Estudiante encontrado: " + this.estudianteService.buscarPorId(4).getNombre());
            
            // Actualizar un estudiante
            Estudiante estudianteActualizar = this.estudianteService.buscarPorId(12);
            estudianteActualizar.setApellido("Gomez Act");
            this.estudianteService.actualizar(estudianteActualizar);

            // Eliminar un estudiante por su ID
            this.estudianteService.eliminar(6);
            return 0;
        }

    }

}
