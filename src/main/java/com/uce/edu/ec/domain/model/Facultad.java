package com.uce.edu.ec.domain.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "facultad")
public class Facultad {

    @Id
    @SequenceGenerator(name = "seq_facultad_generator", sequenceName = "seq_facultad", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_facultad_generator")
    @Column(name = "fac_id")
    private Integer id;

    @Column(name = "fac_nombre")
    private String nombre;

    @Column(name = "fac_decano")
    private String decano;

    @OneToMany(mappedBy = "facultad", cascade = CascadeType.ALL)
    private List<Carrera> carreras = new ArrayList<>();

}
