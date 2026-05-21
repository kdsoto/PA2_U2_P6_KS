package com.uce.edu.ec.application.service;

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
}
