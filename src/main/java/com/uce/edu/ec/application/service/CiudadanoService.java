package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Ciudadano;
import com.uce.edu.ec.domain.repository.CiudadanoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CiudadanoService {

    @Inject
    private CiudadanoRepository ciudadanoRepository;

    public void crearCiudadano(Ciudadano ciudadano) {

        this.ciudadanoRepository.crear(ciudadano);
    }
}
