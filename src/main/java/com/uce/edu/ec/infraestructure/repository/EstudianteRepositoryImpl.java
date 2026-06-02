package com.uce.edu.ec.infraestructure.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.uce.edu.ec.domain.model.Estudiante;
import com.uce.edu.ec.domain.repository.EstudianteRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.transaction.Transactional;

@ApplicationScoped
// La anotación @ApplicationScoped indica que esta clase es un bean de ámbito de
// aplicación, lo que significa que se creará una única instancia de esta clase
// y se compartirá en toda la aplicación. Esto es útil para los repositorios, ya
// que generalmente no necesitan mantener estado específico de la sesión o del
// usuario.
@Transactional
// La anotación @Transactional indica que los métodos de esta clase deben
// ejecutarse dentro de una transacción. Esto es importante para garantizar la
// integridad de los datos al realizar operaciones de creación, lectura,
// actualización o eliminación en la base de datos. Si alguna operación falla,
// la transacción se revertirá automáticamente, asegurando que la base de datos
// permanezca en un estado consistente.
public class EstudianteRepositoryImpl implements EstudianteRepository {

    // Principal gestor que gestiona e implementa los métodos definidos en la
    // interfaz EstudianteRepository para realizar operaciones CRUD en la entidad
    // Estudiante.
    @Inject
    private EntityManager em;

    @Override
    public void create(Estudiante estudiante) {
        // persist se utiliza para insertar una nueva entidad en la base de datos. Si el
        // estudiante ya existe, se lanzará una excepción.
        this.em.persist(estudiante);
    }

    @Override
    public Estudiante read(Integer id) {
        // find se utiliza para buscar una entidad por su clave primaria. Si el
        // estudiante con el id proporcionado existe, se devuelve la entidad; de lo
        // contrario, se devuelve null.
        return this.em.find(Estudiante.class, id);
    }

    @Override
    public void update(Estudiante estudiante) {
        // merge se utiliza para actualizar una entidad existente en la base de datos.
        // Si el estudiante no existe, se insertará como nuevo registro.
        this.em.merge(estudiante);
    }

    @Override
    public void delete(Integer id) {
        // remove se utiliza para eliminar una entidad de la base de datos. Si el
        // estudiante con el id proporcionado no existe, no se hará nada.
        Estudiante estudiante = this.read(id);
        if (estudiante != null) {
            this.em.remove(estudiante);
        }
    }

    // Types Query
    @Override
    public List<Estudiante> findall() {
        // createQuery se utiliza para crear una consulta JPQL (Java Persistence Query
        // Language) que selecciona todos los estudiantes de la base de datos. El
        // resultado se devuelve como una lista de objetos Estudiante.
        TypedQuery<Estudiante> myQuery = this.em.createQuery("SELECT e FROM Estudiante e", Estudiante.class);
        return myQuery.getResultList();
    }

    @Override
    public List<Estudiante> findByNombre(String nombre) {
        // createQuery se utiliza para crear una consulta JPQL que selecciona
        // estudiantes cuyo nombre coincide con el parámetro proporcionado. El resultado
        // se devuelve como una lista de objetos Estudiante.
        TypedQuery<Estudiante> myQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.nombre = :nombre1",
                Estudiante.class);
        myQuery.setParameter("nombre1", nombre);
        return myQuery.getResultList();
    }

    @Override
    public Estudiante findByCedula(String cedula) {
        // createQuery se utiliza para crear una consulta JPQL que selecciona
        // estudiantes cuya cédula coincide con el parámetro proporcionado. El resultado
        // se devuelve como una lista de objetos Estudiante.
        TypedQuery<Estudiante> myQuery = this.em.createQuery("SELECT e FROM Estudiante e WHERE e.cedula = :cedula1",
                Estudiante.class);
        myQuery.setParameter("cedula1", cedula);
        // return myQuery.getSingleResult();
        return myQuery.getResultStream().findFirst().orElse(null);
    }

    // 1.2 Named Query
    @Override
    public List<Estudiante> selectByGenero(String genero) {
        // createNamedQuery se utiliza para crear una consulta JPQL basada en una
        // consulta nombrada
        Query myQuery = this.em.createNamedQuery("Estudiante.findByGenero");
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();
    }

    @Override
    public List<Estudiante> selectByGeneroTyped(String genero) {
        // createNamedQuery se utiliza para crear una consulta JPQL basada en una
        // consulta nombrada
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.findByGenero", Estudiante.class);
        myQuery.setParameter("genero", genero);
        return myQuery.getResultList();
    }

    @Override
    public List<Estudiante> buscarPorRangoFecha(LocalDate inicio, LocalDate fin) {
        TypedQuery<Estudiante> myQuery = this.em.createNamedQuery("Estudiante.buscarPorRangoFecha", Estudiante.class);
        myQuery.setParameter("inicio", inicio);
        myQuery.setParameter("fin", fin);
        return myQuery.getResultList();
    }

    @Override
    public Long contar() {
        TypedQuery<Long> myQuery = this.em.createNamedQuery("Estudiante.contar", Long.class);
        return myQuery.getSingleResult();
    }

    // Native Query
    @Override
    @SuppressWarnings("unchecked")
    public List<Estudiante> seleccionarTodosNative() {
        Query myQuery = this.em.createNativeQuery("SELECT * FROM estudiante", Estudiante.class);
        return myQuery.getResultList();
    }

    // 3 Criteria API Query
    // Construccion de Queris Dinamicos
    @Override
    public List<Estudiante> findAllCriteria() {
        // Crear una instancia de la clase que va ha ser la encargada de esta construccion
        CriteriaBuilder cb = this.em.getCriteriaBuilder();

        // Definir el tipo de objeto que se va a retornar mi consulta
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);

        // Se define las entidades del From de mi consulta
        Root<Estudiante> root= myQuery.from(Estudiante.class);

        // Se define el tipo de SQL de mi consulta se va a trabajar : SELECT
        myQuery.select(root);

        // Terminamos de contruir mi Query
        // Transformamos mi Query a una consulta ejecutable
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> findByNombreCriterial(String nombre) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root <Estudiante> root = myQuery.from(Estudiante.class);
        // equal (1. quue atributo se va a comparar, 2. valor a comparar)
        Predicate p1 = cb.equal(root.get("nombre"), nombre);
        myQuery.select(root).where(p1);
        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

    @Override
    public List<Estudiante> findByNombreApellidoCriterial(String nombre, String apellido) {
        CriteriaBuilder cb = this.em.getCriteriaBuilder();
        CriteriaQuery<Estudiante> myQuery = cb.createQuery(Estudiante.class);
        Root <Estudiante> root = myQuery.from(Estudiante.class);
        List<Predicate> predicates = new ArrayList<>();
        if(nombre != null){
            Predicate p1 = cb.equal(root.get("nombre"), nombre);
            predicates.add(p1);
        }
        if(apellido != null){
            Predicate p2 = cb.equal(root.get("apellido"), apellido);
            predicates.add(p2);
        }

        myQuery.select(root).where(predicates);

        TypedQuery<Estudiante> query = this.em.createQuery(myQuery);
        return query.getResultList();
    }

}
