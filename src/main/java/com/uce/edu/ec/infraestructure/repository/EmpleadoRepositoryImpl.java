package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Empleado;
import com.uce.edu.ec.domain.repository.EmpleadoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpleadoRepositoryImpl implements EmpleadoRepository {

    @Inject
    private EntityManager entityManager;

    @Override
    public void crearEmpleado(Empleado empleado) {
        this.entityManager.persist(empleado);

    }

}