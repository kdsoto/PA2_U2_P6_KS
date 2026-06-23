package com.uce.edu.ec.taller.application.service;

import com.uce.edu.ec.taller.domain.model.Cuenta;
import com.uce.edu.ec.taller.domain.repository.CuentaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaService {

    @Inject
    private CuentaRepository cuentaRepository;

    public void crearCuenta(Cuenta cuenta) {
        this.cuentaRepository.crearCuenta(cuenta);
    }

}
