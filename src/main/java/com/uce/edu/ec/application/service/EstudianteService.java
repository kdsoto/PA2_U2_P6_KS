package com.uce.edu.ec.application.service;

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
}
