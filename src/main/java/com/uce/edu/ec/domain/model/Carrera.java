package com.uce.edu.ec.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "carrera")
public class Carrera {

    @Id
    @SequenceGenerator(name = "seq_carrera_generador", sequenceName = "seq_carrera", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_carrera_generador")
    @Column(name = "car_id")
    private Integer id;

    @Column(name = "car_nombre")
    private String nombre;

    @Column(name = "car_duracion")
    private int duracion;

    @ManyToOne
    @JoinColumn(name = "fac_id")
    private Facultad facultad;
}
