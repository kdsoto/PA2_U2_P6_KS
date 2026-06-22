package com.uce.edu.ec.domain.model;

import java.util.*;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "libro")
@ToString(exclude = "autores")
@Getter
@Setter
public class Libro {

    @Id
    @SequenceGenerator(name = "seq_libro_generador", sequenceName = "seq_libro", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_libro_generador")
    @Column(name = "lib_id")
    private Integer id;

    @Column(name = "lib_titulo")
    private String titulo;

    @Column(name = "lib_anio_publicacion")
    private int anioPublicacion;

    @ManyToMany(mappedBy = "libros", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Autor> autores;
}
