package cl.mipatita.backend.service;

import cl.mipatita.backend.dto.PerfilRequest;
import cl.mipatita.backend.dto.UsuarioResponse;
import cl.mipatita.backend.exception.RecursoNoEncontradoException;
import cl.mipatita.backend.model.Rol;
import cl.mipatita.backend.model.Usuario;
import cl.mipatita.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Datos de los usuarios.
 * Resguardo de datos: cada cliente solo puede leer y cambiar SUS datos,
 * porque el correo se saca del token (no de lo que mande el navegador).
 */
@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    @Transactional(readOnly = true)
    public UsuarioResponse miPerfil(String correo) {
        return UsuarioResponse.desde(buscar(correo));
    }

    @Transactional
    public UsuarioResponse actualizarPerfil(String correo, PerfilRequest datos) {
        Usuario usuario = buscar(correo);
        usuario.setNombre(datos.getNombre().trim());
        usuario.setTelefono(vacioANulo(datos.getTelefono()));
        usuario.setDireccion(vacioANulo(datos.getDireccion()));
        return UsuarioResponse.desde(usuarioRepository.save(usuario));
    }

    /** Solo para el ADMIN: la lista de clientes (sin contrasenas). */
    @Transactional(readOnly = true)
    public List<UsuarioResponse> listarClientes() {
        return usuarioRepository.findByRol(Rol.CLIENTE).stream().map(UsuarioResponse::desde).toList();
    }

    private Usuario buscar(String correo) {
        return usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe el usuario."));
    }

    private String vacioANulo(String texto) {
        return texto == null || texto.isBlank() ? null : texto.trim();
    }
}
