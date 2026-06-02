package com.uce.edu.ec.domain.repository;

import java.time.LocalDate;
import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;

public interface EstudianteRepository {
    // Implementar los métodos necesarios para realizar operaciones CRUD (Crear,
    // Leer, Actualizar, Eliminar) en la entidad Estudiante
    void create(Estudiante estudiante);

    Estudiante read(Integer id);

    void update(Estudiante estudiante);

    void delete(Integer id);

    public List<Estudiante> findall();

    public List<Estudiante> findByNombre(String nombre);

    public Estudiante findByCedula(String cedula);

    List<Estudiante> selectByGenero(String genero);

    List<Estudiante> selectByGeneroTyped(String nombre);

    List<Estudiante> buscarPorRangoFecha(LocalDate inicio, LocalDate fin);

    Long contar();

    List<Estudiante> seleccionarTodosNative();

    List<Estudiante> findAllCriteria();

    public List<Estudiante> findByNombreCriterial(String nombre);

    List<Estudiante> findByNombreApellidoCriterial(String nombre, String apellido);
}
