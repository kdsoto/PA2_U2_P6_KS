package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.ProfesorRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor) {
        this.profesorRepository.create(profesor);
    }

    public Profesor buscarPorId(Integer id) {
        return this.profesorRepository.read(id);
    }

    public void actualizar(Profesor profesor) {
        this.profesorRepository.update(profesor);
    }

    public void eliminar(Integer id) {
        this.profesorRepository.delete(id);
    }

    public java.util.List<Profesor> listarTodos() {
        return this.profesorRepository.findAll();
    }

    public java.util.List<Profesor> buscarPorNombre(String nombre) {
        return this.profesorRepository.findByNombre(nombre);
    }

    public Profesor buscarPorEmail(String email) {
        return this.profesorRepository.findByEmail(email);
    }

    public java.util.List<Profesor> buscarPorMateria(String materia) {
        return this.profesorRepository.findByMateria(materia);
    }

    public java.util.List<Profesor> buscarPorEspecialidad(String especialidad) {
        return this.profesorRepository.findByEspecialidad(especialidad);
    }

    public java.util.List<Profesor> buscarPorApellido(String apellido) {
        return this.profesorRepository.findByApellido(apellido);
    }

    public java.util.List<Profesor> buscarMayores28() {
        return this.profesorRepository.buscarMayores28();
    }

    public Long contarProfesores() {
        return this.profesorRepository.contar();
    }

    public java.util.List<Profesor> buscarNombreNative(String nombre) {
        return this.profesorRepository.buscarNombreNative(nombre);
    }

}
