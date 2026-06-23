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

}
