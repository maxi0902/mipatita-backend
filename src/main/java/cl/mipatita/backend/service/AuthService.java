package cl.mipatita.backend.service;

import cl.mipatita.backend.dto.AuthResponse;
import cl.mipatita.backend.dto.LoginRequest;
import cl.mipatita.backend.dto.RegistroRequest;
import cl.mipatita.backend.dto.UsuarioResponse;
import cl.mipatita.backend.exception.CorreoDuplicadoException;
import cl.mipatita.backend.model.Rol;
import cl.mipatita.backend.model.Usuario;
import cl.mipatita.backend.repository.UsuarioRepository;
import cl.mipatita.backend.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Inicio de sesion y registro.
 * - login: busca el correo, compara la contrasena con el hash BCrypt y entrega un token.
 * - registro: crea siempre un CLIENTE (nadie se puede registrar como ADMIN).
 */
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest datos) {
        Usuario usuario = usuarioRepository.findByCorreo(normalizar(datos.getCorreo()))
                .filter(u -> passwordEncoder.matches(datos.getPassword(), u.getPassword()))
                .orElseThrow(() -> new BadCredentialsException("Credenciales incorrectas"));
        return new AuthResponse(tokenService.crearToken(usuario), UsuarioResponse.desde(usuario));
    }

    @Transactional
    public AuthResponse registrar(RegistroRequest datos) {
        String correo = normalizar(datos.getCorreo());
        if (usuarioRepository.existsByCorreo(correo)) {
            throw new CorreoDuplicadoException("Ya existe una cuenta con ese correo.");
        }
        Usuario nuevo = Usuario.builder()
                .nombre(datos.getNombre().trim())
                .correo(correo)
                .password(passwordEncoder.encode(datos.getPassword())) // se guarda el hash, no la contrasena
                .rol(Rol.CLIENTE)
                .build();
        usuarioRepository.save(nuevo);
        return new AuthResponse(tokenService.crearToken(nuevo), UsuarioResponse.desde(nuevo));
    }

    private String normalizar(String correo) {
        return correo.trim().toLowerCase();
    }
}
