package com.uce.edu.ec.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "materia")
public class Materia {

    @Id
    @SequenceGenerator(name = "seq_materia_generador", sequenceName = "seq_materia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_materia")
    @Column(name = "mat_id")
    private Integer id;

    @Column(name = "mat_nombre")
    private String nombre;

    @Column(name = "mat_numero_creditos")
    private Integer numeroCreditos;

    @ManyToMany(mappedBy = "materias", cascade = CascadeType.PERSIST)
    @JoinTable(name = "alumno_materia",
            joinColumns = @JoinColumn(name = "alma_id_materia"),
            inverseJoinColumns = @JoinColumn(name = "alma_id_alumno"))
    private List<Alumno> alumnos;

}
