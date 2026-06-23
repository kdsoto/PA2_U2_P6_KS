package com.uce.edu.ec.taller.application.service;

import com.uce.edu.ec.taller.domain.model.Transferencia;
import com.uce.edu.ec.taller.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class TranferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;

    public void realizarTransferencia(Transferencia transferencia) {
        this.transferenciaRepository.insertarTransferencia(transferencia);
    }
}
