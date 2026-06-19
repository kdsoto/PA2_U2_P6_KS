package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Facultad;
import com.uce.edu.ec.domain.repository.FacultadRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class FacultadService {

    @Inject
    private FacultadRepository facultadRepository;

    public void crearFacultad(Facultad facultad) {
        this.facultadRepository.guardar(facultad);
    }

    public Facultad buscarFacultad(Integer id) {
        return this.facultadRepository.buscarPorId(id);
    }

    public void actualizarFacultad(Facultad facultad) {
        this.facultadRepository.actualizar(facultad);
    }

    public void eliminarFacultad(Integer id) {
        this.facultadRepository.eliminar(id);
    }


}
