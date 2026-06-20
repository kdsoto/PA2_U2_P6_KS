package com.uce.edu.ec.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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
import lombok.ToString;

@Getter
@Setter
@Entity
@ToString(exclude = "materias")
@Table(name = "alumno")
public class Alumno {

    @Id
    @SequenceGenerator(name = "seq_alumno_generador", sequenceName = "seq_alumno", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_alumno")
    @Column(name = "alu_id")
    private Integer id;

    @Column(name = "alu_nombre")
    private String nombre;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    //JOIN TABLE PARA LA RELACION MUCHOS A MUCHOS ENTRE ALUMNO Y MATERIA
    @JoinTable(name = "alumno_materia",
            joinColumns = @JoinColumn(name = "alu_id"),
            inverseJoinColumns = @JoinColumn(name = "mat_id"))
    private List<Materia> materias;

}
