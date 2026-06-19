package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Autor;
import com.uce.edu.ec.domain.repository.AutorRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class AutorService {

    @Inject
    private AutorRepository autorRepository;

    public void crearAutor(Autor autor) {
        this.autorRepository.crearAutor(autor);
    }

    public Autor buscarAutor(Integer id) {
        return this.autorRepository.buscarAutor(id);
    }

    public void actualizarAutor(Autor autor) {
        this.autorRepository.actualizarAutor(autor);
    }

    public void eliminarAutor(Integer id) {
        this.autorRepository.eliminarAutor(id);
    }

}
