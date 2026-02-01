# Mi Primer Foro - Desafío Alura
## Creado por: Lucio Vita

¡Hola! Este es mi proyecto para el desafío de Alura Latam. Estoy estudiando Java y Spring Boot, y esta es la API REST que construí para practicar lo que aprendí sobre controladores, repositorios, seguridad con JWT y bases de datos.

## 🚀 Tecnologías que usé:
- Java 17 (¡aprendiendo a usar las nuevas versiones!)
- Spring Boot 3.2.0
- Spring Security + JWT (esto fue lo más difícil pero quedó genial)
- H2 Database (para no renegar con instalaciones de bases de datos por ahora)
- Maven
- Lombok (para escribir menos código aburrido)

## 📋 Requisitos Previos

- JDK 17 o superior
- Maven 3.6+
- Insomnia, Postman o cualquier cliente REST

## 🔧 Instalación y Ejecución

### 1. Clonar o descargar el proyecto

### 2. Compilar el proyecto
```bash
mvn clean install
```

### 3. Ejecutar la aplicación
```bash
mvn spring-boot:run
```

La aplicación se iniciará en `http://localhost:8080`

## 📊 Base de Datos

El proyecto usa H2 Database en memoria para desarrollo. Los datos se reinician cada vez que se inicia la aplicación.

### Acceder a la consola H2
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:forumdb`
- Usuario: `sa`
- Contraseña: (dejar vacío)

### Usuarios de prueba
Todos los usuarios tienen la contraseña: `123456`

- juan@email.com
- maria@email.com
- luciomartinvita@gmail.com (¡Este soy yo!)

## 🔐 Autenticación

La API usa JWT (JSON Web Tokens) para autenticación. Los tokens son válidos por 2 horas.

### Endpoints de Autenticación

#### 1. Registrar nuevo usuario
```http
POST /auth/register
Content-Type: application/json

{
  "nombre": "Tu Nombre",
  "email": "tu@email.com",
  "password": "tucontraseña"
}
```

**Respuesta exitosa (201 Created):**
```json
{
  "mensaje": "Usuario registrado exitosamente",
  "email": "tu@email.com"
}
```

#### 2. Login (Obtener Token)
```http
POST /auth/login
Content-Type: application/json

{
  "email": "juan@email.com",
  "password": "123456"
}
```

**Respuesta exitosa (200 OK):**
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer"
}
```

## 📝 Endpoints de Tópicos

### 1. Listar todos los tópicos (público)
```http
GET /topicos
```

**Respuesta (200 OK):**
```json
[
  {
    "id": 1,
    "titulo": "¿Cómo usar Spring Security?",
    "mensaje": "Tengo dudas sobre cómo implementar autenticación con JWT",
    "curso": "Spring Boot",
    "usuarioId": 1,
    "nombreUsuario": "Juan Pérez",
    "fechaCreacion": "2024-01-28T10:30:00",
    "estado": "ABIERTO"
  }
]
```

### 2. Obtener un tópico por ID (público)
```http
GET /topicos/{id}
```

### 3. Crear un nuevo tópico (requiere autenticación)
```http
POST /topicos
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Mi pregunta sobre Java",
  "mensaje": "¿Cómo funciona la herencia en Java?",
  "curso": "Java Básico",
  "usuarioId": 1
}
```

**Respuesta exitosa (201 Created):**
```json
{
  "id": 4,
  "titulo": "Mi pregunta sobre Java",
  "mensaje": "¿Cómo funciona la herencia en Java?",
  "curso": "Java Básico",
  "usuarioId": 1,
  "nombreUsuario": "Juan Pérez",
  "fechaCreacion": "2024-01-28T11:00:00",
  "estado": "ABIERTO"
}
```

### 4. Actualizar un tópico (requiere autenticación)
```http
PUT /topicos/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Título actualizado",
  "mensaje": "Mensaje actualizado",
  "curso": "Java Avanzado",
  "usuarioId": 1
}
```

### 5. Eliminar un tópico (requiere autenticación)
```http
DELETE /topicos/{id}
Authorization: Bearer {token}
```

**Respuesta exitosa (200 OK):** Body vacío

## 🧪 Probando con Insomnia/Postman

### Paso 1: Registrar un usuario (opcional)
Si quieres crear tu propio usuario, usa el endpoint `/auth/register`

### Paso 2: Obtener token
1. Crea una petición POST a `http://localhost:8080/auth/login`
2. En el body (JSON), envía:
```json
{
  "email": "juan@email.com",
  "password": "123456"
}
```
3. Copia el token de la respuesta

### Paso 3: Listar tópicos
1. Crea una petición GET a `http://localhost:8080/topicos`
2. No necesitas autenticación para esta petición

### Paso 4: Crear un tópico
1. Crea una petición POST a `http://localhost:8080/topicos`
2. En la pestaña Auth/Authorization:
   - Tipo: Bearer Token
   - Token: (pega el token copiado en el paso 2)
3. En el body (JSON), envía:
```json
{
  "titulo": "Mi nuevo tópico",
  "mensaje": "Este es el contenido de mi tópico",
  "curso": "Spring Boot",
  "usuarioId": 1
}
```

### Paso 5: Eliminar un tópico
1. Crea una petición DELETE a `http://localhost:8080/topicos/1`
2. En la pestaña Auth/Authorization:
   - Tipo: Bearer Token
   - Token: (pega el token)

## 📁 Estructura del Proyecto

```
forum-api/
├── src/
│   ├── main/
│   │   ├── java/com/alura/forum/
│   │   │   ├── controller/          # Controladores REST
│   │   │   │   ├── AuthenticationController.java
│   │   │   │   └── TopicoController.java
│   │   │   ├── dto/                 # Data Transfer Objects
│   │   │   │   ├── LoginRequest.java
│   │   │   │   ├── TokenResponse.java
│   │   │   │   ├── TopicoRequest.java
│   │   │   │   └── TopicoResponse.java
│   │   │   ├── exception/           # Manejo de excepciones
│   │   │   │   ├── GlobalExceptionHandler.java
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   └── ValidationException.java
│   │   │   ├── model/               # Entidades JPA
│   │   │   │   ├── Topico.java
│   │   │   │   └── Usuario.java
│   │   │   ├── repository/          # Repositorios JPA
│   │   │   │   ├── TopicoRepository.java
│   │   │   │   └── UsuarioRepository.java
│   │   │   ├── security/            # Configuración de seguridad
│   │   │   │   ├── AuthenticationService.java
│   │   │   │   ├── SecurityConfiguration.java
│   │   │   │   ├── SecurityFilter.java
│   │   │   │   └── TokenService.java
│   │   │   ├── service/             # Lógica de negocio
│   │   │   │   └── TopicoService.java
│   │   │   └── ForumApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── data.sql
│   └── test/
└── pom.xml
```

## 🔒 Códigos de Estado HTTP

- `200 OK` - Operación exitosa
- `201 Created` - Recurso creado exitosamente
- `400 Bad Request` - Error de validación
- `401 Unauthorized` - Credenciales inválidas
- `403 Forbidden` - Sin autenticación/autorización
- `404 Not Found` - Recurso no encontrado
- `500 Internal Server Error` - Error del servidor

## 🎨 Personalización

Puedes personalizar el proyecto:

1. **Cambiar la base de datos a MySQL:**
   - En `pom.xml`: descomentar MySQL y comentar H2
   - En `application.properties`: configurar MySQL

2. **Agregar más campos a Topico:**
   - Editar `Topico.java`
   - Actualizar los DTOs correspondientes

3. **Implementar respuestas a tópicos:**
   - Crear entidad `Respuesta`
   - Crear relación con `Topico`
   - Agregar endpoints correspondientes

4. **Agregar paginación:**
   - Usar `Pageable` en los repositorios
   - Modificar los controllers para aceptar parámetros de paginación

## 🐛 Solución de Problemas

### Error: "Port 8080 already in use"
Cambia el puerto en `application.properties`:
```properties
server.port=8081
```

### Error: "Unable to find @SpringBootApplication"
Verifica que la clase principal esté en el paquete raíz (`com.alura.forum`)

### Los datos no se cargan en H2
Verifica que `data.sql` esté en `src/main/resources/`

## 📚 Recursos Adicionales

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Security](https://spring.io/projects/spring-security)
- [JWT.io](https://jwt.io/)

## 👥 Autor

**Lucio Vita**
- Email: luciomartinvita@gmail.com
- Estudiante en Alura Latam

Este proyecto lo hice con mucho esfuerzo mientras hacía los cursos de Java. ¡Espero que les guste!
