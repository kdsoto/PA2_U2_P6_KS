package com.uce.edu.ec.application.service;

import java.time.LocalDateTime;

import com.uce.edu.ec.domain.model.Credencial;
import com.uce.edu.ec.domain.model.Profesor;
import com.uce.edu.ec.domain.repository.CredencialRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CredencialService {

    @Inject
    private CredencialRepository credencialRepository;

    public void guardar(Credencial credencial) {
        this.credencialRepository.create(credencial);
    }

    public Credencial buscar(Integer id) {
        return this.credencialRepository.read(id);
    }

    public void actualizar(Credencial credencial) {
        this.credencialRepository.update(credencial);
    }

    public void eliminar(Integer id) {
        this.credencialRepository.delete(id);
    }

    public void crearProfesor(Profesor profesor) {
        this.credencialRepository.crearProfesor(profesor);
    }
}
