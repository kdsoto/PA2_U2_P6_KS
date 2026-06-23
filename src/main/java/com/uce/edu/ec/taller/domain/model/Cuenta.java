package com.uce.edu.ec.taller.domain.model;

import java.math.BigDecimal;
import java.util.*;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString(exclude = {"transferenciasEnviadas", "transferenciasRecibidas"})
@Entity
@Table(name = "cuenta")
public class Cuenta {

    @Id
    @SequenceGenerator(name = "seq_cuenta_generador", sequenceName = "seq_cuenta", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_cuenta_generador")
    @Column(name = "cta_id")
    private Integer id;

    @Column(name = "cta_nombre")
    private String nombre;

    @Column(name = "cta_apellido")
    private String apellido;

    @Column(name = "cta_numero_cuenta", unique = true)
    private Integer numeroCuenta;

    @Column(name = "cta_saldo")
    private BigDecimal saldo;

    @OneToMany(mappedBy = "cuentaOrigen", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Transferencia> transferenciasEnviadas;

    @OneToMany(mappedBy = "cuentaDestino", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Transferencia> transferenciasRecibidas;

}
