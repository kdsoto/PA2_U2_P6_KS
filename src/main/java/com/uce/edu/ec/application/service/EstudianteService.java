package com.uce.edu.ec.application.service;

import java.time.LocalDate;
import java.util.List;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    // Casos de uso relacionados con estudiantes

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante) {
        // Lógica para guardar un estudiante
        this.estudianteRepository.create(estudiante);
    }

    public Estudiante buscarPorId(Integer id) {
        // Lógica para buscar un estudiante por su ID
        return this.estudianteRepository.read(id);
    }

    public void actualizar(Estudiante estudiante) {
        // Lógica para actualizar un estudiante
        this.estudianteRepository.update(estudiante);
    }

    public void eliminar(Integer id) {
        // Lógica para eliminar un estudiante por su ID
        this.estudianteRepository.delete(id);
    }

    public List<Estudiante> listarTodos() {
        // Lógica para listar todos los estudiantes
        return this.estudianteRepository.findall();
    }

    public Iterable<Estudiante> buscarPorNombre(String nombre) {
        // Lógica para buscar estudiantes por su nombre
        return this.estudianteRepository.findByNombre(nombre);
    }

    public Estudiante buscarPorCedula(String cedula) {
        // Lógica para buscar estudiantes por su cédula
        Estudiante estudiante = this.estudianteRepository.findByCedula(cedula);
        if (estudiante == null) {
            throw new RuntimeException("No se encontró ningún estudiante con la cédula: " + cedula);
        }
        return estudiante;
    }

    public List<Estudiante> buscarPorGenero(String genero) {
        // Lógica para buscar estudiantes por su género
        return this.estudianteRepository.selectByGenero(genero);
    }

    public List<Estudiante> buscarPorGeneroTyped(String genero) {
        // Lógica para buscar estudiantes por su género utilizando TypedQuery
        return this.estudianteRepository.selectByGeneroTyped(genero);
    }

    public List<Estudiante> buscarPorRangoFecha(LocalDate inicio, LocalDate fin) {
        // Lógica para buscar estudiantes por un rango de fechas
        return this.estudianteRepository.buscarPorRangoFecha(inicio, fin);
    }

    public Long contarEstudiantes() {
        // Lógica para contar el número total de estudiantes
        return this.estudianteRepository.contar();
    }

    public List<Estudiante> seleccionarTodosNative() {
        // Lógica para seleccionar todos los estudiantes utilizando una consulta nativa
        return this.estudianteRepository.seleccionarTodosNative();
    }

    public List<Estudiante> findAllCriteria() {
        // Lógica para seleccionar todos los estudiantes utilizando Criteria API
        return this.estudianteRepository.findAllCriteria();
    }

    public List<Estudiante> findByNombreCriterial(String nombre) {
        // Lógica para buscar estudiantes por su nombre utilizando Criteria API
        return this.estudianteRepository.findByNombreCriterial(nombre);
    }

    public List<Estudiante> findByNombreApellidoCriterial(String nombre, String apellido) {
        // Lógica para buscar estudiantes por su nombre y apellido utilizando Criteria API
        return this.estudianteRepository.findByNombreApellidoCriterial(nombre, apellido);
    }
}
