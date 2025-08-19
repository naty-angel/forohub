# Foro Hub - API REST con Spring Boot

Este proyecto implementa un CRUD de **tópicos** con autenticación **JWT** y persistencia en **MySQL**.

## Requisitos
- Java 17+
- Maven 3.9+
- MySQL 8+
- IntelliJ IDEA (recomendado)

## Configuración rápida
1. Crea una base de datos vacía llamada `forohub` en MySQL.
2. Edita `src/main/resources/application.yml` y cambia `username` y `password` a los de tu MySQL.
3. (Opcional) Ajusta `app.jwt.secret` por una clave segura (Base64).
4. En IntelliJ: **File > Open** y selecciona esta carpeta. Espera el indexado y descarga de dependencias.
5. Ejecuta `ForoHubApplication`.

Se creará un usuario admin: `admin / admin123`.

## Endpoints principales
- `POST /api/auth/register` – Registro
- `POST /api/auth/login` – Login (devuelve **token JWT**)
- `POST /api/topics` – Crear tópico (autenticado)
- `GET /api/topics` – Listar
- `GET /api/topics/{id}` – Ver detalle
- `PUT /api/topics/{id}` – Actualizar
- `DELETE /api/topics/{id}` – Eliminar

## Probar con Postman
1. Importa `ForoHub.postman_collection.json`.
2. Crea una variable de entorno `baseUrl = http://localhost:8080`.
3. Ejecuta **Auth - Register**, luego **Auth - Login** (se guarda `{{token}}` automáticamente).
4. Ejecuta las requests de `Topics` usando el token.

## Probar con VS Code (REST Client)
- Instala la extensión **REST Client**.
- Abre `ForoHub.http` y ejecuta cada request. Pega el token JWT donde dice `{{TOKEN}}`.

## Notas
- El modelo de datos básico incluye `User`, `Role` y `Topic`.
- Las validaciones están hechas con `jakarta.validation`.
- Seguridad con `Spring Security 6` y `JWT`.
- CORS abierto a `http://localhost:3000` y `:5173` para frontends locales.

¡Éxito! 🚀
