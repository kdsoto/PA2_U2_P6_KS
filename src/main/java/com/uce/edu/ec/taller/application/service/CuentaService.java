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

        if (cuentaRepository.existeNumeroCuenta(cuenta.getNumeroCuenta())) {
            throw new RuntimeException("El número de cuenta ya existe.");
        }

        cuentaRepository.crearCuenta(cuenta);

        System.out.println("Cuenta creada correctamente.");
    }

    public Cuenta buscarPorNumeroCuenta(Integer numeroCuenta) {
        return cuentaRepository.obtenerCuentaPorNumero(numeroCuenta);
    }

    public void actualizarCuenta(Cuenta cuenta) {
        if (!cuentaRepository.existeNumeroCuenta(cuenta.getNumeroCuenta())) {
            throw new RuntimeException("La cuenta no existe.");
        }

        cuentaRepository.actualizarCuenta(cuenta);

        System.out.println("Cuenta actualizada correctamente.");
    }

    

}
