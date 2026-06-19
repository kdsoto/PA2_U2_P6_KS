package com.uce.edu.ec.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "libro")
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

    @ManyToMany(mappedBy = "libros")
    private List<Autor> autores = new ArrayList<>();
}
