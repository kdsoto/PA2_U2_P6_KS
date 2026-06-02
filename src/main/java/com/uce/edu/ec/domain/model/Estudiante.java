package com.uce.edu.ec.domain.model;

import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

// Entity sirve para mapear una clase a una tabla de la base de datos
@Entity
// Table sirve para especificar el nombre de la tabla en la base de datos
@Table(name = "estudiante")
// NamedQuery sirve para definir una consulta JPQL con nombre que se puede
// reutilizar en toda la aplicación
@NamedQueries({
        @NamedQuery(name = "Estudiante.findByGenero", query = "SELECT e FROM Estudiante e WHERE e.genero = :genero"),
        @NamedQuery(name = "Estudiante.findByApellido", query = "SELECT e FROM Estudiante e WHERE e.apellido = :apellido"),
        @NamedQuery(name = "Estudiante.buscarPorRangoFecha", query = "SELECT e FROM Estudiante e WHERE e.fechaNacimiento BETWEEN :inicio AND :fin"),
        @NamedQuery(name = "Estudiante.contar", query = "SELECT COUNT(e) FROM Estudiante e ")

})

public class Estudiante {

    // Cada atributo de la clase se mapea a una columna de la tabla de la base de
    // datos
    // Column sirve para especificar el nombre de la columna en la tabla de la base
    // de datos
    // GeneratedValue sirve para especificar la estrategia de generación de la clave
    // primaria
    // SequenceGenerator sirve para especificar el nombre de la secuencia y el
    // tamaño de la asignación
    @SequenceGenerator(name = "seq_estudiante_generador", sequenceName = "seq_estudiante", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_estudiante_generador")
    @Column(name = "est_id")
    @Id
    private Integer id;
    @Column(name = "est_nombre")
    private String nombre;
    @Column(name = "est_apellido")
    private String apellido;
    @Column(name = "est_genero")
    private String genero;
    @Column(name = "est_fecha_nacimiento")
    private LocalDate fechaNacimiento;
    @Column(name = "est_cedula", unique = true)
    private String cedula;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();

        sb.append("Estudiante: \nId=").append(id);
        sb.append("\nNombre: ").append(nombre);
        sb.append(" Apellido: ").append(apellido);
        sb.append("\nGénero: ").append(genero);
        sb.append("\nFecha de Nacimiento: ").append(fechaNacimiento);
        sb.append("\nCédula: ").append(cedula);
        return sb.toString();

    }

}
