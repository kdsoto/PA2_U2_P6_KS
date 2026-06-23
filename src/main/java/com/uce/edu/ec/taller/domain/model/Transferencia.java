package com.uce.edu.ec.taller.domain.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@ToString(exclude = {"cuentaOrigen", "cuentaDestino"})
@Entity
@Table(name = "transferencia")
public class Transferencia {

    @Id
    @SequenceGenerator(name = "seq_transferencia_generador", sequenceName = "seq_transferencia", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_transferencia_generador")
    @Column(name = "transf_id")
    private Integer id;

    @Column(name = "transf_monto")
    private BigDecimal monto;

    @Column(name = "transf_fecha")
    private LocalDate fecha;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cuenta_origen", referencedColumnName = "cta_id")
    private Cuenta cuentaOrigen;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cuenta_destino", referencedColumnName = "cta_id")
    private Cuenta cuentaDestino;
}
