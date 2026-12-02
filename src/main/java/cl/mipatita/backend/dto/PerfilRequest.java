package cl.mipatita.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Datos que el cliente puede cambiar en "Mi cuenta". El correo y el rol no se cambian aqui. */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PerfilRequest {

    @NotBlank(message = "El nombre es obligatorio.")
    @Size(max = 80, message = "El nombre no puede tener más de 80 caracteres.")
    private String nombre;

    @Pattern(regexp = "^$|^\\+?[0-9 ]{8,15}$", message = "El teléfono debe tener entre 8 y 15 números.")
    private String telefono;

    @Size(max = 150, message = "La dirección no puede tener más de 150 caracteres.")
    private String direccion;
}
