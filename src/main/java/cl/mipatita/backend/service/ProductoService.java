package cl.mipatita.backend.service;

import cl.mipatita.backend.dto.ProductoRequest;
import cl.mipatita.backend.exception.RecursoNoEncontradoException;
import cl.mipatita.backend.model.Producto;
import cl.mipatita.backend.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Capa de servicio: aqui esta la logica del CRUD de productos.
 * El controlador solo recibe la peticion; el servicio decide que hacer
 * y usa el repositorio para leer y escribir en SQLite.
 *
 * @RequiredArgsConstructor (Lombok) crea el constructor que recibe el repositorio.
 */
@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;

    /** READ: todos los productos, o solo los de una seccion. */
    @Transactional(readOnly = true)
    public List<Producto> listar(String seccion) {
        if (seccion == null || seccion.isBlank()) {
            return productoRepository.findAll();
        }
        return productoRepository.findBySeccion(seccion);
    }

    /** READ: un producto por su id. */
    @Transactional(readOnly = true)
    public Producto obtener(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el producto con id " + id + "."));
    }

    /** CREATE */
    @Transactional
    public Producto crear(ProductoRequest datos) {
        Producto nuevo = new Producto();
        copiarDatos(datos, nuevo);
        return productoRepository.save(nuevo);
    }

    /** UPDATE */
    @Transactional
    public Producto actualizar(Long id, ProductoRequest datos) {
        Producto existente = obtener(id);
        copiarDatos(datos, existente);
        return productoRepository.save(existente);
    }

    /** DELETE */
    @Transactional
    public void eliminar(Long id) {
        Producto existente = obtener(id);
        productoRepository.delete(existente);
    }

    private void copiarDatos(ProductoRequest datos, Producto producto) {
        producto.setNombre(datos.getNombre().trim());
        producto.setCategoria(datos.getCategoria().trim());
        producto.setDescripcion(datos.getDescripcion().trim());
        producto.setPrecio(datos.getPrecio());
        producto.setImagen(datos.getImagen().trim());
        producto.setSeccion(datos.getSeccion());
        producto.setDestacado(Boolean.TRUE.equals(datos.getDestacado()));
    }
}
