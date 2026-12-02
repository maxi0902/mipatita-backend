package cl.mipatita.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Entidad JPA: cada objeto Producto es una fila de la tabla "productos" en SQLite.
 * Lombok genera los getters, setters, constructores y el builder,
 * asi la clase queda solo con los campos.
 */
@Entity
@Table(name = "productos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 60)
    private String categoria;

    @Column(nullable = false, length = 500)
    private String descripcion;

    /** Precio en pesos chilenos, sin decimales. */
    @Column(nullable = false)
    private Integer precio;

    /** Ruta de la foto dentro del frontend, por ejemplo /assets/Comida1.jpg */
    @Column(nullable = false)
    private String imagen;

    /** Seccion de la tienda donde aparece: "cachorros" o "adultos". */
    @Column(nullable = false, length = 20)
    private String seccion;

    /** true si aparece en la portada (Inicio). */
    @Column(nullable = false)
    private boolean destacado;
}
