package com.uce.edu.ec;

import java.util.ArrayList;
import java.util.List;

import com.uce.edu.ec.application.service.AutorService;
import com.uce.edu.ec.domain.model.Autor;
import com.uce.edu.ec.domain.model.Libro;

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
        private AutorService autorService;

        @Override
        public int run(String... args) throws Exception {

            Autor autor1 = new Autor();
            autor1.setNombre("Gabriel García Márquez");
            autor1.setNacionalidad("Colombiana");

            Autor autor2 = new Autor();
            autor2.setNombre("Mario Vargas Llosa");
            autor2.setNacionalidad("Peruana");

            Libro libro1 = new Libro();
            libro1.setTitulo("Cien años de soledad");
            libro1.setAnioPublicacion(1967);

            Libro libro2 = new Libro();
            libro2.setTitulo("El otoño del patriarca");
            libro2.setAnioPublicacion(1975);

            Libro libro3 = new Libro();
            libro3.setTitulo("La ciudad y los perros");
            libro3.setAnioPublicacion(1963);

            List<Libro> librosAutor1 = new ArrayList<>();
            librosAutor1.add(libro1);
            librosAutor1.add(libro2);
            autor1.setLibros(librosAutor1);

            List<Libro> librosAutor2 = new ArrayList<>();
            librosAutor2.add(libro3);
            autor2.setLibros(librosAutor2);

            List<Autor> autoresLibro1 = new ArrayList<>();
            autoresLibro1.add(autor1);
            libro1.setAutores(autoresLibro1);

            List<Autor> autoresLibro2 = new ArrayList<>();
            autoresLibro2.add(autor1);
            libro2.setAutores(autoresLibro2);

            List<Autor> autoresLibro3 = new ArrayList<>();
            autoresLibro3.add(autor2);
            libro3.setAutores(autoresLibro3);

            this.autorService.crearAutor(autor1);
            this.autorService.crearAutor(autor2);

            return 0;
        }
    }
}