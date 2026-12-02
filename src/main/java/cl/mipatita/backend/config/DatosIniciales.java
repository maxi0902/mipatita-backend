package cl.mipatita.backend.config;

import cl.mipatita.backend.model.Producto;
import cl.mipatita.backend.model.Rol;
import cl.mipatita.backend.model.Usuario;
import cl.mipatita.backend.repository.ProductoRepository;
import cl.mipatita.backend.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Carga los datos iniciales la primera vez que se levanta la API
 * (cuando las tablas de SQLite estan vacias):
 * - los 5 productos que antes estaban en public/data/productos.json
 * - un usuario ADMIN y un usuario CLIENTE de prueba (ver README.md)
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DatosIniciales implements CommandLineRunner {

    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (productoRepository.count() == 0) {
            productoRepository.saveAll(List.of(
                    Producto.builder().nombre("Purina Pro Plan Cachorros").categoria("Comidas Secas")
                            .descripcion("Fórmula rica en pollo y arroz. Ideal para un crecimiento fuerte.")
                            .precio(22990).imagen("/assets/Comida1.jpg").seccion("cachorros").destacado(true).build(),
                    Producto.builder().nombre("Royal Canin Sensible").categoria("Comidas Húmedas")
                            .descripcion("Con vitaminas y prebióticos. Excelente para digestiones sensibles.")
                            .precio(24990).imagen("/assets/Comida2.jpg").seccion("cachorros").destacado(true).build(),
                    Producto.builder().nombre("Purina Salmón (6 unidades)").categoria("Comida Adultos")
                            .descripcion("Elaborado con salmón real. Mantiene el pelaje brillante.")
                            .precio(32990).imagen("/assets/Comida3.jpg").seccion("adultos").destacado(false).build(),
                    Producto.builder().nombre("Champion Dog Carnes (6)").categoria("Comida Adultos")
                            .descripcion("Mix de carnes premium con la energía para su rutina diaria.")
                            .precio(58490).imagen("/assets/Comida4.jpg").seccion("adultos").destacado(true).build(),
                    Producto.builder().nombre("Bocados Rellenos (12)").categoria("Snacks y Premios")
                            .descripcion("Crujientes por fuera y suaves por dentro. Perfectos como premio.")
                            .precio(42990).imagen("/assets/Comida5.jpg").seccion("adultos").destacado(false).build()
            ));
            log.info("Se cargaron los productos iniciales en SQLite.");
        }
        crearUsuarioSiNoExiste("Administrador MiPatita", "admin@mipatita.cl", "Admin2026", Rol.ADMIN);
        crearUsuarioSiNoExiste("Cliente de Prueba", "cliente@mipatita.cl", "Cliente2026", Rol.CLIENTE);
    }

    private void crearUsuarioSiNoExiste(String nombre, String correo, String password, Rol rol) {
        if (!usuarioRepository.existsByCorreo(correo)) {
            usuarioRepository.save(Usuario.builder()
                    .nombre(nombre).correo(correo)
                    .password(passwordEncoder.encode(password))
                    .rol(rol).build());
            log.info("Se creo el usuario de prueba {} ({}).", correo, rol);
        }
    }
}
