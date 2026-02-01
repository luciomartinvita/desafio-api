# 🚀 GUÍA DE INICIO RÁPIDO - Forum API

## ✅ ¡Tu API está lista!

He creado tu API REST de foro completa con todas las funcionalidades solicitadas. Aquí está todo lo que necesitas saber para empezar.

## 📦 ¿Qué incluye el proyecto?

✅ **Autenticación JWT** - Login y registro de usuarios
✅ **CRUD completo de Tópicos** - Crear, listar, actualizar y eliminar
✅ **Spring Security** - Protección de endpoints
✅ **Base de datos H2** - Lista para usar (en memoria)
✅ **Datos de prueba** - 3 usuarios y 3 tópicos pre-cargados
✅ **Validaciones** - Todos los campos validados
✅ **Manejo de errores** - Mensajes claros y códigos HTTP correctos

## 🏃‍♂️ Cómo ejecutar la aplicación

### Opción 1: Usando la terminal

```bash
# 1. Navegar a la carpeta del proyecto
cd forum-api

# 2. Compilar el proyecto
mvn clean install

# 3. Ejecutar la aplicación
mvn spring-boot:run
```

### Opción 2: Usando tu IDE (IntelliJ IDEA, Eclipse, VS Code)

1. Abre el proyecto en tu IDE
2. Busca la clase `ForumApiApplication.java`
3. Haz clic derecho → "Run" o presiona el botón de ejecutar ▶️

## 🌐 La aplicación estará disponible en:

```
http://localhost:8080
```

## 🧪 Probando la API

### Usuarios de prueba (contraseña: 123456)
- juan@email.com
- maria@email.com
- carlos@email.com

### Paso 1: Hacer Login
```http
POST http://localhost:8080/auth/login

{
  "email": "juan@email.com",
  "password": "123456"
}
```

**Respuesta:** Te dará un token JWT

### Paso 2: Listar Tópicos
```http
GET http://localhost:8080/topicos
```

### Paso 3: Crear un Tópico
```http
POST http://localhost:8080/topicos
Authorization: Bearer {tu-token-aqui}

{
  "titulo": "Mi primer tópico",
  "mensaje": "Este es el contenido",
  "curso": "Java",
  "usuarioId": 1
}
```

## 📚 Documentación Completa

El proyecto incluye 3 documentos importantes:

1. **README.md** - Documentación técnica completa
2. **GUIA_PRUEBAS_INSOMNIA.md** - Guía paso a paso para probar con Insomnia
3. **Este archivo** - Inicio rápido

## 🗂️ Estructura del Proyecto

```
forum-api/
├── src/main/java/com/alura/forum/
│   ├── controller/      # ← Endpoints REST (AuthenticationController, TopicoController)
│   ├── dto/            # ← Objetos de transferencia de datos
│   ├── model/          # ← Entidades (Usuario, Topico)
│   ├── repository/     # ← Acceso a base de datos
│   ├── security/       # ← JWT y configuración de seguridad
│   ├── service/        # ← Lógica de negocio
│   ├── exception/      # ← Manejo de errores
│   └── ForumApiApplication.java  # ← ¡Ejecuta esto!
├── src/main/resources/
│   ├── application.properties  # ← Configuración
│   └── data.sql               # ← Datos de prueba
├── pom.xml             # ← Dependencias Maven
└── README.md           # ← Documentación
```

## 🎯 Endpoints Principales

| Método | URL | Auth | Descripción |
|--------|-----|------|-------------|
| POST | `/auth/login` | No | Obtener token |
| POST | `/auth/register` | No | Registrar usuario |
| GET | `/topicos` | No | Listar todos |
| POST | `/topicos` | ✅ Sí | Crear tópico |
| GET | `/topicos/{id}` | No | Ver un tópico |
| PUT | `/topicos/{id}` | ✅ Sí | Actualizar |
| DELETE | `/topicos/{id}` | ✅ Sí | Eliminar |

## 🔐 Consola de Base de Datos H2

Puedes ver la base de datos en tu navegador:

```
URL: http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:forumdb
Usuario: sa
Contraseña: (dejar vacío)
```

## 💡 Próximos Pasos

1. **Prueba la API** usando Insomnia o Postman
2. **Lee GUIA_PRUEBAS_INSOMNIA.md** para instrucciones detalladas
3. **Personaliza** - Agrega tus propias funcionalidades:
   - Sistema de respuestas a tópicos
   - Categorías de cursos
   - Sistema de votación
   - Búsqueda y filtros
   - Paginación

## 🆘 Solución de Problemas

### "Port 8080 already in use"
Otro programa está usando el puerto 8080. Opciones:
- Cierra ese programa
- Cambia el puerto en `application.properties`: `server.port=8081`

### "mvn: command not found"
Maven no está instalado:
- Instala Maven: https://maven.apache.org/install.html
- O usa tu IDE que incluye Maven integrado

### Los datos no aparecen
Reinicia la aplicación - H2 es una base de datos en memoria

## 🎨 Personalización

### Cambiar a MySQL
1. En `pom.xml`: Descomentar dependencia MySQL
2. En `application.properties`: Configurar MySQL
3. Crear base de datos: `CREATE DATABASE forumdb;`

### Agregar más campos a Topico
1. Editar `model/Topico.java`
2. Actualizar DTOs (`TopicoRequest`, `TopicoResponse`)
3. Ajustar el servicio si es necesario

## ✅ Checklist de Verificación

- [ ] Java 17+ instalado (`java -version`)
- [ ] Maven instalado (`mvn -version`)
- [ ] Puerto 8080 disponible
- [ ] Proyecto compilado sin errores
- [ ] Aplicación ejecutándose
- [ ] Endpoints respondiendo
- [ ] Login funcionando
- [ ] CRUD de tópicos funcionando

## 🎉 ¡Felicitaciones!

Tienes una API REST completa y funcional. Ahora puedes:

1. Probarla con Insomnia/Postman
2. Personalizarla a tu gusto
3. Agregar nuevas funcionalidades
4. Compartirla en tu portafolio
5. Conectarla con un frontend

---

**¿Necesitas ayuda?**
- Revisa el README.md para documentación técnica completa
- Lee GUIA_PRUEBAS_INSOMNIA.md para guía de pruebas detallada
- Los comentarios en el código explican cada parte

**¡Mucho éxito con tu proyecto! 🚀**
