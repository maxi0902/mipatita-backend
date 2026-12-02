package cl.mipatita.backend.exception;

/** Se lanza al registrar un correo que ya existe (responde 409). */
public class CorreoDuplicadoException extends RuntimeException {

    public CorreoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
