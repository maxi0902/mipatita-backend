package cl.mipatita.backend.model;

/**
 * Perfiles de usuario de MiPatita.
 * ADMIN: administra el catalogo (crear, editar y eliminar productos).
 * CLIENTE: compra en la tienda y ve sus propios datos en "Mi cuenta".
 */
public enum Rol {
    ADMIN,
    CLIENTE
}
