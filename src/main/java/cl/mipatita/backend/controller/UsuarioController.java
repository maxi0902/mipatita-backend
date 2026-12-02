package cl.mipatita.backend.controller;

import cl.mipatita.backend.dto.PerfilRequest;
import cl.mipatita.backend.dto.UsuarioResponse;
import cl.mipatita.backend.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 *   GET /api/usuarios/me  -> mis datos (cualquier usuario con sesion)
 *   PUT /api/usuarios/me  -> cambiar mis datos
 *   GET /api/usuarios     -> lista de clientes (solo ADMIN)
 *
 * El correo sale del token (jwt.getSubject()), no de la URL:
 * asi nadie puede pedir los datos de otra persona.
 */
@RestController
@RequestMapping("/api/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/me")
    public UsuarioResponse miPerfil(@AuthenticationPrincipal Jwt jwt) {
        return usuarioService.miPerfil(jwt.getSubject());
    }

    @PutMapping("/me")
    public UsuarioResponse actualizarPerfil(@AuthenticationPrincipal Jwt jwt, @Valid @RequestBody PerfilRequest datos) {
        return usuarioService.actualizarPerfil(jwt.getSubject(), datos);
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<UsuarioResponse> listarClientes() {
        return usuarioService.listarClientes();
    }
}
