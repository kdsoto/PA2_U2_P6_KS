package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Materia;
import com.uce.edu.ec.domain.repository.MateriaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MateriaService {

    @Inject
    private MateriaRepository materiaRepository;

    public void insertarMateria(Materia materia) {
        this.materiaRepository.insertarMateria(materia);
    }

    public Materia buscarMateria(Integer id) {
        return this.materiaRepository.buscarMateriaPorId(id);
    }
}
