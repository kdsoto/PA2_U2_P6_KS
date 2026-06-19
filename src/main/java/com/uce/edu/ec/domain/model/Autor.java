package com.uce.edu.ec.domain.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "autor")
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

    @ManyToMany(cascade = CascadeType.ALL)
    @JoinTable(
            name = "autor_libro",
            joinColumns = @JoinColumn(name = "id_autor"),
            inverseJoinColumns = @JoinColumn(name = "id_libro")
    )
    private List<Libro> libros = new ArrayList<>();

}
