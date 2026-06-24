package com.uce.edu.ec.taller.infraestructure.repository;

import com.uce.edu.ec.taller.domain.model.Cuenta;
import com.uce.edu.ec.taller.domain.repository.CuentaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CuentaRepositoryImpl implements CuentaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void crearCuenta(Cuenta cuenta) {
        this.em.persist(cuenta);
    }

    @Override
    public Cuenta obtenerCuentaPorNumero(Integer numeroCuenta) {
        return em.createQuery(
                "SELECT c FROM Cuenta c WHERE c.numeroCuenta = :numero",
                Cuenta.class)
                .setParameter("numero", numeroCuenta)
                .getResultStream()
                .findFirst()
                .orElse(null);
    }

    @Override
    public void actualizarCuenta(Cuenta cuenta) {
        em.merge(cuenta);
    }

    @Override
    public boolean existeNumeroCuenta(Integer numeroCuenta) {
        Long cantidad = em.createQuery(
                "SELECT COUNT(c) FROM Cuenta c WHERE c.numeroCuenta = :numero",
                Long.class)
                .setParameter("numero", numeroCuenta)
                .getSingleResult();

        return cantidad > 0;
    }

}
