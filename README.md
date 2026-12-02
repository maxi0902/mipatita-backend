# MiPatita Shop · Backend (API REST)

API REST de la tienda **MiPatita Shop**, hecha con **Spring Boot**. La usa el frontend en React ([mipatita-frontend](https://github.com/maxi0902/mipatita-frontend)).

| Tecnología | Para qué se usa |
|---|---|
| **Spring Boot 4.2** (Java 21) | El servidor y la API REST |
| **Maven** (con `mvnw`, no hay que instalarlo) | Descarga las librerías y compila |
| **Spring Data JPA** + Hibernate | Guarda los objetos Java como filas de la base de datos |
| **SQLite** | La base de datos: un solo archivo, `mipatita.db` |
| **Lombok** | Genera getters, setters, constructores y builders |
| **Spring Security** + **JWT** | Login con token y control de acceso por rol |
| **Bean Validation** | Revisa los datos que llegan (`@NotBlank`, `@Min`, `@Email`…) |

## Cómo ejecutarlo

Se necesita **Java 21**. Maven no hace falta instalarlo: viene el wrapper `mvnw`.

```bash
# Windows (PowerShell o CMD)
mvnw.cmd spring-boot:run

# Git Bash, Linux o Mac
./mvnw spring-boot:run
```

La API queda en **http://localhost:8080/api**. La primera vez crea el archivo `mipatita.db` con las tablas y carga los datos iniciales.

Pruebas del backend (JUnit + MockMvc):

```bash
./mvnw test
```

## Usuarios de prueba

Se crean solos al levantar la API (clase `DatosIniciales`):

| Rol | Correo | Contraseña |
|---|---|---|
| ADMIN | admin@mipatita.cl | Admin2026 |
| CLIENTE | cliente@mipatita.cl | Cliente2026 |

Un cliente nuevo también se puede registrar desde la página `/registro` del frontend.

## Endpoints

| Método | Ruta | Quién puede | Qué hace |
|---|---|---|---|
| POST | `/api/auth/login` | Todos | Inicia sesión y devuelve el token JWT |
| POST | `/api/auth/registro` | Todos | Crea una cuenta de CLIENTE |
| GET | `/api/productos` | Todos | Lista los productos (`?seccion=cachorros` filtra) |
| GET | `/api/productos/{id}` | Todos | Un producto |
| POST | `/api/productos` | ADMIN | Crea un producto |
| PUT | `/api/productos/{id}` | ADMIN | Actualiza un producto |
| DELETE | `/api/productos/{id}` | ADMIN | Elimina un producto |
| GET | `/api/usuarios/me` | Con sesión | Mis datos (sin contraseña) |
| PUT | `/api/usuarios/me` | Con sesión | Cambiar mi nombre, teléfono y dirección |
| GET | `/api/usuarios` | ADMIN | Lista de clientes |

Respuestas de error: **400** datos inválidos (con el error de cada campo), **401** sin sesión o token inválido, **403** sin permiso para esa acción, **404** no existe, **409** correo ya registrado.

## Arquitectura

```
src/main/java/cl/mipatita/backend
├── controller/   ← recibe las peticiones HTTP (ProductoController, AuthController, UsuarioController)
├── service/      ← la lógica: CRUD, login, registro y perfil
├── repository/   ← acceso a SQLite con Spring Data JPA
├── model/        ← entidades JPA (Producto, Usuario) y el enum Rol
├── dto/          ← lo que entra y sale de la API, con sus validaciones
├── security/     ← SecurityConfig (reglas, CORS, BCrypt, JWT) y TokenService
├── exception/    ← errores como JSON claro (GlobalExceptionHandler)
└── config/       ← DatosIniciales: productos y usuarios de prueba
```

El flujo de una petición: **Controller → Service → Repository → SQLite**.

## Seguridad

- Las contraseñas se guardan con **BCrypt** (un hash): nunca en texto plano y nunca se devuelven.
- Al iniciar sesión, la API entrega un **token JWT** firmado con la clave del servidor. El token dice quién es (`sub` = correo) y su `rol`.
- React manda el token en cada petición: `Authorization: Bearer <token>`.
- Spring revisa la firma y la fecha del token. Si alguien lo cambia a mano, la firma deja de calzar y responde **401**.
- El **rol** decide qué puede hacer cada uno: solo ADMIN crea, edita y borra productos (si no, **403**).
- `/api/usuarios/me` saca el correo del token: cada cliente ve y cambia **solo sus datos**.
