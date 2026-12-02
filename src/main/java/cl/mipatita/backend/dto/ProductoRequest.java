package cl.mipatita.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Datos que llegan desde React al crear o editar un producto.
 * Las anotaciones validan en el servidor, aunque el frontend ya valido antes:
 * nunca se confia solo en la validacion del navegador.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoRequest {

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 100, message = "El nombre no puede tener mas de 100 caracteres.")
    private String nombre;

    @NotBlank(message = "La categoria es obligatoria.")
    @Size(max = 60, message = "La categoria no puede tener mas de 60 caracteres.")
    private String categoria;

    @NotBlank(message = "La descripcion es obligatoria.")
    @Size(max = 500, message = "La descripcion no puede tener mas de 500 caracteres.")
    private String descripcion;

    @NotNull(message = "El precio es obligatorio.")
    @Min(value = 1, message = "El precio debe ser mayor que 0.")
    private Integer precio;

    @NotBlank(message = "La imagen es obligatoria.")
    private String imagen;

    @NotBlank(message = "La seccion es obligatoria.")
    @Pattern(regexp = "cachorros|adultos", message = "La seccion debe ser cachorros o adultos.")
    private String seccion;

    /** Si no viene, se toma como false. */
    private Boolean destacado;
}
