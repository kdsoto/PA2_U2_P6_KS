package com.uce.edu.ec.application.service;

import com.uce.edu.ec.domain.model.Cliente;
import com.uce.edu.ec.domain.repository.ClienteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class ClienteService {

    @Inject
    private ClienteRepository clienteRepository;

    public void crearCliente(Cliente cliente) {
        this.clienteRepository.create(cliente);
    }

    public Cliente buscarCliente(Integer id) {
        return this.clienteRepository.read(id);
    }

    public void actualizarCliente(Cliente cliente) {
        this.clienteRepository.update(cliente);
    }

    public void eliminarCliente(Integer id) {
        this.clienteRepository.delete(id);
    }
}
