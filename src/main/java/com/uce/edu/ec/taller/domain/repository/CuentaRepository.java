package com.uce.edu.ec.taller.domain.repository;

import com.uce.edu.ec.taller.domain.model.Cuenta;

public interface CuentaRepository {

    void crearCuenta(Cuenta cuenta);

    Cuenta obtenerCuentaPorNumero(Integer numeroCuenta);

    void actualizarCuenta(Cuenta cuenta);

    boolean existeNumeroCuenta(Integer numeroCuenta);
}
