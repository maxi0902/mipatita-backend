package cl.mipatita.backend.controller;

import cl.mipatita.backend.dto.ProductoRequest;
import cl.mipatita.backend.model.Producto;
import cl.mipatita.backend.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

/**
 * Controlador REST del CRUD de productos.
 *   GET    /api/productos        -> listar (publico)
 *   GET    /api/productos/{id}   -> ver uno (publico)
 *   POST   /api/productos        -> crear (solo ADMIN)
 *   PUT    /api/productos/{id}   -> actualizar (solo ADMIN)
 *   DELETE /api/productos/{id}   -> eliminar (solo ADMIN)
 * Quien puede hacer que se define en SecurityConfig.
 */
@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @GetMapping
    public List<Producto> listar(@RequestParam(required = false) String seccion) {
        return productoService.listar(seccion);
    }

    @GetMapping("/{id}")
    public Producto obtener(@PathVariable Long id) {
        return productoService.obtener(id);
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody ProductoRequest datos) {
        Producto creado = productoService.crear(datos);
        return ResponseEntity.created(URI.create("/api/productos/" + creado.getId())).body(creado);
    }

    @PutMapping("/{id}")
    public Producto actualizar(@PathVariable Long id, @Valid @RequestBody ProductoRequest datos) {
        return productoService.actualizar(id, datos);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        productoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
