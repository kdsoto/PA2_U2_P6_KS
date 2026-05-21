package com.uce.edu.ec.infraestructure.repository;

import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
// La anotación @ApplicationScoped indica que esta clase es un bean de ámbito de aplicación, lo que significa que se creará una única instancia de esta clase y se compartirá en toda la aplicación. Esto es útil para los repositorios, ya que generalmente no necesitan mantener estado específico de la sesión o del usuario.
@Transactional
public class EstudianteRepositoryImpl implements EstudianteRepository {

    // Principal gestor que gestiona e implementa los métodos definidos en la interfaz EstudianteRepository para realizar operaciones CRUD en la entidad Estudiante.
    @Inject
    private EntityManager em;

    @Override
    public void create(Estudiante estudiante) {
        // persist se utiliza para insertar una nueva entidad en la base de datos. Si el estudiante ya existe, se lanzará una excepción.
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante read(Integer id) {
        // find se utiliza para buscar una entidad por su clave primaria. Si el estudiante con el id proporcionado existe, se devuelve la entidad; de lo contrario, se devuelve null.
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void update(Estudiante estudiante) {
        // merge se utiliza para actualizar una entidad existente en la base de datos. Si el estudiante no existe, se insertará como nuevo registro.
        this.em.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        // remove se utiliza para eliminar una entidad de la base de datos. Si el estudiante con el id proporcionado no existe, no se hará nada.
       Estudiante estudiante = this.read(id);
       if (estudiante != null) {
        this.em.remove(estudiante);
       }
    }

}
