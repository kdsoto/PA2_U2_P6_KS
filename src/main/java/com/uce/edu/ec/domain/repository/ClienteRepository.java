package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Cliente;

public interface ClienteRepository {

    void create(Cliente cliente);

    Cliente read(Integer id);

    void update(Cliente cliente);

    void delete(Integer id);
}
