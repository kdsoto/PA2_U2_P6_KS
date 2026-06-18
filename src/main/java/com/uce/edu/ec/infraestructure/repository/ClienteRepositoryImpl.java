package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Cliente;
import com.uce.edu.ec.domain.repository.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@Transactional
@ApplicationScoped
public class ClienteRepositoryImpl implements ClienteRepository {

     @Inject
    private EntityManager em;
    @Override
    public void create(Cliente cliente) {
        this.em.persist(cliente);

    }

    @Override
    public Cliente read(Integer id) {
        return this.em.find(Cliente.class, id);
    }

    @Override
    public void update(Cliente cliente) {
        this.em.merge(cliente);

    }

    @Override
    public void delete(Integer id) {
        this.em.remove(this.em.find(Cliente.class, id));

    }

}
