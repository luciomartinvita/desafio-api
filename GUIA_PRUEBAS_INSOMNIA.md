# Guía de Pruebas con Insomnia

Esta guía te mostrará paso a paso cómo probar todos los endpoints de la API usando Insomnia.

## 📦 Configuración Inicial de Insomnia

### 1. Instalar Insomnia
Si no lo tienes, descarga Insomnia desde: https://insomnia.rest/download

### 2. Crear un nuevo Request Collection
1. Abre Insomnia
2. Clic en "Create" → "Request Collection"
3. Nombre: "Forum API"

## 🧪 Pruebas Paso a Paso

### PRUEBA 1: Registrar un Nuevo Usuario

**Propósito:** Crear tu propio usuario en el sistema

1. Crea un nuevo request:
   - Nombre: "Register User"
   - Método: POST
   - URL: `http://localhost:8080/auth/register`

2. En la pestaña "Body":
   - Selecciona "JSON"
   - Pega este contenido:
   ```json
   {
     "nombre": "Tu Nombre Completo",
     "email": "tuemail@ejemplo.com",
     "password": "tucontraseña123"
   }
   ```

3. Clic en "Send"

4. **Resultado esperado:**
   - Status: `201 Created`
   - Body:
   ```json
   {
     "mensaje": "Usuario registrado exitosamente",
     "email": "tuemail@ejemplo.com"
   }
   ```

✅ **Usuario creado exitosamente!**

---

### PRUEBA 2: Login (Obtener Token JWT)

**Propósito:** Autenticarse y obtener el token para usar en otras peticiones

1. Crea un nuevo request:
   - Nombre: "Login"
   - Método: POST
   - URL: `http://localhost:8080/auth/login`

2. En la pestaña "Body":
   - Selecciona "JSON"
   - Opción 1 - Usar un usuario de prueba:
   ```json
   {
     "email": "juan@email.com",
     "password": "123456"
   }
   ```
   - Opción 2 - Usar el usuario que creaste:
   ```json
   {
     "email": "tuemail@ejemplo.com",
     "password": "tucontraseña123"
   }
   ```

3. Clic en "Send"

4. **Resultado esperado:**
   - Status: `200 OK`
   - Body:
   ```json
   {
     "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJpc3MiOiJmb3J1bS1hcGkiLCJzdWIiOiJqdWFuQGVtYWlsLmNvbSIsImlkIjoxLCJleHAiOjE3MDY0NTEyMDB9.xxx",
     "type": "Bearer"
   }
   ```

5. **IMPORTANTE:** Copia el token (todo el texto entre las comillas, sin incluir las comillas)
   - Selecciona el token
   - Ctrl+C (Cmd+C en Mac)
   - Lo necesitarás para las siguientes pruebas

✅ **Token obtenido! Ahora puedes hacer peticiones autenticadas**

---

### PRUEBA 3: Listar Todos los Tópicos (SIN autenticación)

**Propósito:** Ver todos los tópicos del foro

1. Crea un nuevo request:
   - Nombre: "List All Topicos"
   - Método: GET
   - URL: `http://localhost:8080/topicos`

2. **NO** necesitas configurar autenticación para esta petición

3. Clic en "Send"

4. **Resultado esperado:**
   - Status: `200 OK`
   - Body (array con tópicos):
   ```json
   [
     {
       "id": 1,
       "titulo": "¿Cómo usar Spring Security?",
       "mensaje": "Tengo dudas sobre cómo implementar autenticación con JWT en Spring Boot",
       "curso": "Spring Boot",
       "usuarioId": 1,
       "nombreUsuario": "Juan Pérez",
       "fechaCreacion": "2024-01-28T10:30:00",
       "estado": "ABIERTO"
     },
     {
       "id": 2,
       "titulo": "Error con JPA",
       "mensaje": "Me sale un error al intentar hacer una consulta con JPA Repository",
       "curso": "Java Persistence",
       "usuarioId": 2,
       "nombreUsuario": "María García",
       "fechaCreacion": "2024-01-28T11:00:00",
       "estado": "ABIERTO"
     }
   ]
   ```

✅ **Lista de tópicos obtenida!**

---

### PRUEBA 4: Crear un Nuevo Tópico (CON autenticación)

**Propósito:** Crear un tópico en el foro

1. Crea un nuevo request:
   - Nombre: "Create Topico"
   - Método: POST
   - URL: `http://localhost:8080/topicos`

2. **Configurar Autenticación:**
   - Ve a la pestaña "Auth"
   - En "Auth Type", selecciona "Bearer Token"
   - En el campo "Token", pega el token que copiaste en la PRUEBA 2
   - Ejemplo: `eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...`

3. En la pestaña "Body":
   - Selecciona "JSON"
   - Pega este contenido:
   ```json
   {
     "titulo": "Mi primera duda sobre Java",
     "mensaje": "¿Cuál es la diferencia entre List y ArrayList?",
     "curso": "Java Básico",
     "usuarioId": 1
   }
   ```
   - **Nota:** Cambia `usuarioId` según el ID de tu usuario (1, 2, 3, etc.)

4. Clic en "Send"

5. **Resultado esperado:**
   - Status: `201 Created`
   - Body:
   ```json
   {
     "id": 4,
     "titulo": "Mi primera duda sobre Java",
     "mensaje": "¿Cuál es la diferencia entre List y ArrayList?",
     "curso": "Java Básico",
     "usuarioId": 1,
     "nombreUsuario": "Juan Pérez",
     "fechaCreacion": "2024-01-28T14:30:00",
     "estado": "ABIERTO"
   }
   ```

6. **Anota el ID del tópico creado** (en este ejemplo: 4)

✅ **Tópico creado exitosamente!**

**Error Común:**
- Si obtienes `403 Forbidden`: verifica que hayas configurado el Bearer Token correctamente
- Si obtienes `401 Unauthorized`: tu token expiró, haz login nuevamente (PRUEBA 2)

---

### PRUEBA 5: Obtener un Tópico por ID

**Propósito:** Ver los detalles de un tópico específico

1. Crea un nuevo request:
   - Nombre: "Get Topico by ID"
   - Método: GET
   - URL: `http://localhost:8080/topicos/1`
   - (Cambia el número 1 por el ID que quieras consultar)

2. **NO** necesitas configurar autenticación para esta petición

3. Clic en "Send"

4. **Resultado esperado:**
   - Status: `200 OK`
   - Body (un solo tópico):
   ```json
   {
     "id": 1,
     "titulo": "¿Cómo usar Spring Security?",
     "mensaje": "Tengo dudas sobre cómo implementar autenticación con JWT en Spring Boot",
     "curso": "Spring Boot",
     "usuarioId": 1,
     "nombreUsuario": "Juan Pérez",
     "fechaCreacion": "2024-01-28T10:30:00",
     "estado": "ABIERTO"
   }
   ```

✅ **Tópico encontrado!**

**Error Común:**
- Si obtienes `404 Not Found`: el ID no existe o el tópico fue eliminado

---

### PRUEBA 6: Actualizar un Tópico (CON autenticación)

**Propósito:** Modificar un tópico existente

1. Crea un nuevo request:
   - Nombre: "Update Topico"
   - Método: PUT
   - URL: `http://localhost:8080/topicos/4`
   - (Usa el ID del tópico que creaste en la PRUEBA 4)

2. **Configurar Autenticación:**
   - Ve a la pestaña "Auth"
   - En "Auth Type", selecciona "Bearer Token"
   - Pega tu token

3. En la pestaña "Body":
   - Selecciona "JSON"
   - Pega este contenido:
   ```json
   {
     "titulo": "Mi duda sobre Java - ACTUALIZADA",
     "mensaje": "Ya entendí la diferencia, pero ahora tengo otra duda sobre interfaces",
     "curso": "Java Intermedio",
     "usuarioId": 1
   }
   ```

4. Clic en "Send"

5. **Resultado esperado:**
   - Status: `200 OK`
   - Body (tópico actualizado):
   ```json
   {
     "id": 4,
     "titulo": "Mi duda sobre Java - ACTUALIZADA",
     "mensaje": "Ya entendí la diferencia, pero ahora tengo otra duda sobre interfaces",
     "curso": "Java Intermedio",
     "usuarioId": 1,
     "nombreUsuario": "Juan Pérez",
     "fechaCreacion": "2024-01-28T14:30:00",
     "estado": "ABIERTO"
   }
   ```

✅ **Tópico actualizado!**

---

### PRUEBA 7: Eliminar un Tópico (CON autenticación)

**Propósito:** Eliminar (desactivar) un tópico

1. Crea un nuevo request:
   - Nombre: "Delete Topico"
   - Método: DELETE
   - URL: `http://localhost:8080/topicos/4`
   - (Usa el ID del tópico que quieres eliminar)

2. **Configurar Autenticación:**
   - Ve a la pestaña "Auth"
   - En "Auth Type", selecciona "Bearer Token"
   - Pega tu token

3. Clic en "Send"

4. **Resultado esperado:**
   - Status: `200 OK`
   - Body: vacío (sin contenido)

5. **Verificar eliminación:**
   - Vuelve a hacer la petición de "List All Topicos" (PRUEBA 3)
   - El tópico con ID 4 ya no debería aparecer en la lista

✅ **Tópico eliminado!**

---

## 🎯 Resumen de Endpoints

| Método | Endpoint | Auth | Descripción |
|--------|----------|------|-------------|
| POST | `/auth/register` | ❌ No | Registrar usuario |
| POST | `/auth/login` | ❌ No | Obtener token |
| GET | `/topicos` | ❌ No | Listar todos |
| GET | `/topicos/{id}` | ❌ No | Obtener por ID |
| POST | `/topicos` | ✅ Sí | Crear tópico |
| PUT | `/topicos/{id}` | ✅ Sí | Actualizar tópico |
| DELETE | `/topicos/{id}` | ✅ Sí | Eliminar tópico |

## 🔐 Recordatorio sobre Tokens

- Los tokens expiran después de 2 horas
- Si obtienes error 401 o 403, obtén un nuevo token haciendo login
- Siempre usa "Bearer" antes del token en la configuración de Auth
- No compartas tus tokens con nadie

## 🐛 Errores Comunes y Soluciones

### Error 403 - Forbidden
**Causa:** No enviaste el token o es inválido
**Solución:** 
1. Verifica que seleccionaste "Bearer Token" en Auth
2. Verifica que copiaste todo el token (muy largo)
3. Obtén un nuevo token haciendo login

### Error 401 - Unauthorized
**Causa:** Credenciales incorrectas o token expirado
**Solución:**
1. Verifica email y password en el login
2. Obtén un nuevo token

### Error 404 - Not Found
**Causa:** El ID del tópico no existe
**Solución:**
1. Lista todos los tópicos para ver los IDs disponibles
2. Usa un ID que exista

### Error 400 - Bad Request
**Causa:** Datos faltantes o inválidos
**Solución:**
1. Verifica que enviaste todos los campos requeridos
2. Verifica el formato JSON
3. Lee el mensaje de error para saber qué campo falta

## ✅ Checklist de Pruebas Completas

- [ ] 1. Registrar un nuevo usuario
- [ ] 2. Hacer login y obtener token
- [ ] 3. Listar todos los tópicos
- [ ] 4. Crear un nuevo tópico
- [ ] 5. Obtener un tópico por ID
- [ ] 6. Actualizar un tópico
- [ ] 7. Eliminar un tópico
- [ ] 8. Verificar que el tópico eliminado no aparece en la lista

¡Felicitaciones! Si completaste todas las pruebas, tu API está funcionando correctamente. 🎉
