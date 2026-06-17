package com.uce.edu.ec.application.service;

import java.time.LocalDateTime;

import com.uce.edu.ec.domain.model.Ciudadano;
import com.uce.edu.ec.domain.model.Empleado;
import com.uce.edu.ec.domain.repository.EmpleadoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpleadoService {

    @Inject
    private EmpleadoRepository empleadoRepository;

    @Inject
    private CiudadanoService ciudadanoService;

    public void crearEmpleado(Empleado empleado) {

        Ciudadano ciudadano = new Ciudadano();
        ciudadano.setCedula(LocalDateTime.now().minusYears(30).toString());
        ciudadano.setNombre("Benito Tocamelo");
        this.ciudadanoService.crearCiudadano(ciudadano);

        ciudadano.setNombre("Cambio");

        empleado.setCiudadano(ciudadano);

        this.empleadoRepository.crearEmpleado(empleado);
    }

}
