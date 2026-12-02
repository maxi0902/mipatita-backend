package cl.mipatita.backend.dto;

import cl.mipatita.backend.model.Usuario;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Lo que la API devuelve de un usuario.
 * Resguardo de datos: NUNCA incluye la contrasena (ni su hash).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioResponse {

    private Long id;
    private String nombre;
    private String correo;
    private String rol;
    private String telefono;
    private String direccion;

    public static UsuarioResponse desde(Usuario usuario) {
        return UsuarioResponse.builder()
                .id(usuario.getId())
                .nombre(usuario.getNombre())
                .correo(usuario.getCorreo())
                .rol(usuario.getRol().name())
                .telefono(usuario.getTelefono())
                .direccion(usuario.getDireccion())
                .build();
    }
}
