package com.uce.edu.ec.domain.repository;

import com.uce.edu.ec.domain.model.Credencial;

public interface CredencialRepository {
    void create(Credencial credencial);

    Credencial read(Integer id);

    void update(Credencial credencial);

    void delete(Integer id);
}
