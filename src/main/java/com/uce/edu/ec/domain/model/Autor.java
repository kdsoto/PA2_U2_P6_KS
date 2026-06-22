package com.uce.edu.ec.domain.model;

import java.util.List;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
@Table(name = "autor")
@ToString(exclude = "libros")
public class Autor {

    @Id
    @SequenceGenerator(name = "seq_autor_generador", sequenceName = "seq_autor", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_autor_generador")
    @Column(name = "aut_id")
    private Integer id;

    @Column(name = "aut_nombre")
    private String nombre;

    @Column(name = "aut_nacionalidad")
    private String nacionalidad;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "autor_libro",
            joinColumns = @JoinColumn(name = "aut_id"),
            inverseJoinColumns = @JoinColumn(name = "lib_id")
    )
    private List<Libro> libros;

}
