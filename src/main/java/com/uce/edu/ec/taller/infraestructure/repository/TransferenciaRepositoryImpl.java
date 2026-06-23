package com.uce.edu.ec.taller.infraestructure.repository;

import com.uce.edu.ec.taller.domain.model.Transferencia;
import com.uce.edu.ec.taller.domain.repository.TransferenciaRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TransferenciaRepositoryImpl implements TransferenciaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertarTransferencia(Transferencia transferencia) {
        em.persist(transferencia);
    }

}
