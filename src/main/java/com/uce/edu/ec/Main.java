package com.uce.edu.ec;

import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.application.service.AlumnoService;
import com.uce.edu.ec.application.service.AutorService;
import com.uce.edu.ec.application.service.LibroService;
import com.uce.edu.ec.application.service.MateriaService;
import com.uce.edu.ec.domain.model.Alumno;
import com.uce.edu.ec.domain.model.Autor;
import com.uce.edu.ec.domain.model.Libro;
import com.uce.edu.ec.domain.model.Materia;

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
        private LibroService libroService;

        @Inject
        private AutorService autorService;

        @Override
        public int run(String... args) throws Exception {

            Libro l1 = new Libro();
            l1.setTitulo("El Principito");
            l1.setAnioPublicacion(1996);

            Libro l2 = new Libro();
            l2.setTitulo("El Alquimista");
            l2.setAnioPublicacion(1988);

            Libro l3 = new Libro();
            l3.setTitulo("El Señor de los Anillos");
            l3.setAnioPublicacion(1954);

            this.libroService.crearLibro(l1);
            this.libroService.crearLibro(l2);
            this.libroService.crearLibro(l3);

            Autor a1 = new Autor();
            a1.setNombre("Antoine de Saint-Exupéry");
            a1.setNacionalidad("Francesa");

            Autor a2 = new Autor();
            a2.setNombre("Paulo Coelho");
            a2.setNacionalidad("Brasileña");

            List<Libro> librosAutor1 = List.of(l1);
            a1.setLibros(librosAutor1);

            List<Libro> librosAutor2 = List.of(l2, l3);
            a2.setLibros(librosAutor2);

            this.autorService.crearAutor(a1);
            this.autorService.crearAutor(a2);

            Libro libroBuscado = this.libroService.buscarLibro(l1.getId());
            if (libroBuscado != null) {
                System.out.println("Libro: " + libroBuscado.getTitulo() + ", Año: " + libroBuscado.getAnioPublicacion());
                System.out.println("Autores del libro:");
            }

            Autor autor = this.autorService.buscarAutor(a1.getId());
            if (autor != null) {
                System.out.println("Autor: " + autor.getNombre() + ", Nacionalidad: " + autor.getNacionalidad());
                System.out.println("Libros del autor:");
            }

            return 0;
        }
    }
}