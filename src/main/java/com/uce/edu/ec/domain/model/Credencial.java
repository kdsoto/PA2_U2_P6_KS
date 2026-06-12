package com.uce.edu.ec.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "credencial")
public class Credencial {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_credencial")
    @SequenceGenerator(name = "seq_credencial", sequenceName = "seq_credencial", allocationSize = 1)
    @Column(name = "cre_id")
    private Integer id;

    @Column(name = "cre_codigo")
    private String codigo;

    @Column(name = "cre_fecha_emision")
    private String fechaEmision;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public void setFechaEmision(String fechaEmision) {
        this.fechaEmision = fechaEmision;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder()
        .append("Credencial\nId: ").append(id)
        .append("\nCodigo: ").append(codigo)
        .append("\nFecha de Emision: ").append(fechaEmision);
        return sb.toString();
    }


}
