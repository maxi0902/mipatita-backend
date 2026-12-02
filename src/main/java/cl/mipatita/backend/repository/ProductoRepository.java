package cl.mipatita.backend.repository;

import cl.mipatita.backend.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Repositorio (Spring Data JPA): Spring crea solo la implementacion.
 * JpaRepository ya trae findAll, findById, save y deleteById (el CRUD).
 */
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    /** Consulta derivada del nombre del metodo: WHERE seccion = ? */
    List<Producto> findBySeccion(String seccion);
}
