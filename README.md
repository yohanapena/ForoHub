# ForoHub - API REST con Spring Boot y JWT

Una API REST completa para un foro de discusión, construida con Spring Boot 4.0.3, Spring Security y autenticación basada en JWT.

## 📋 Descripción

ForoHub es una API que permite gestionar tópicos (temas de discusión) en un foro con autenticación y control de acceso mediante JWT tokens. Los usuarios pueden crear, consultar, actualizar y eliminar tópicos solo si están autenticados.

## 🚀 Tecnologías

- **Spring Boot** 4.0.3
- **Spring Security** - Autenticación y autorización
- **JWT (Auth0)** - Token basado en HMAC256
- **MySQL** 8.0 - Base de datos
- **JPA/Hibernate** 7.2.4 - ORM
- **Flyway** - Migraciones de base de datos
- **Maven** - Gestor de dependencias
- **BCrypt** - Cifrado de contraseñas

## 📦 Requisitos Previos

- Java 17 o superior
- MySQL 8.0 instalado y corriendo
- Maven 3.x

## ⚙️ Configuración

### 1. Base de Datos

Crear la base de datos en MySQL:

```sql
CREATE DATABASE forohub;
```

### 2. Propiedades de la Aplicación

Modificar `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/forohub
spring.datasource.username=root
spring.datasource.password=tu_contraseña

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true

jwt.secret=tu_clave_secreta_muy_segura
jwt.expiration=3600000
```

### 3. Compilar y Ejecutar

```bash
# Compilar
./mvnw.cmd clean compile

# Ejecutar
./mvnw.cmd spring-boot:run
```

La aplicación se iniciará en `http://localhost:8080`

## 🔐 Autenticación

### Obtener JWT Token

**Endpoint**: `POST /auth/login`

**Request**:
```json
{
  "username": "admin",
  "password": "secret"
}
```

**Response**:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9..."
}
```

### Usar el Token

Incluir el token en el header de todas las solicitudes protegidas:

```
Authorization: Bearer <tu_token_jwt>
```

### Registro de Nuevo Usuario

**Endpoint**: `POST /auth/register`

**Request**:
```json
{
  "username": "nuevo_usuario",
  "password": "contraseña"
}
```

## 📚 Endpoints de la API

### Autenticación (Sin protección)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| POST | `/auth/login` | Generar token JWT |
| POST | `/auth/register` | Registrar nuevo usuario |

### Tópicos (Requieren JWT)

| Método | Endpoint | Descripción |
|--------|----------|-------------|
| GET | `/topicos` | Listar todos los tópicos |
| POST | `/topicos` | Crear nuevo tópico |
| GET | `/topicos/{id}` | Obtener detalle de un tópico |
| PUT | `/topicos/{id}` | Actualizar un tópico |
| DELETE | `/topicos/{id}` | Eliminar un tópico |

## 💡 Ejemplos de Uso

### 1. Login y obtener token

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","password":"secret"}'
```

### 2. Listar tópicos

```bash
curl -X GET http://localhost:8080/topicos \
  -H "Authorization: Bearer <token>"
```

### 3. Crear nuevo tópico

```bash
curl -X POST http://localhost:8080/topicos \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "titulo":"Mi primer tópico",
    "mensaje":"Este es el contenido de mi tópico",
    "cursoId":1
  }'
```

### 4. Actualizar tópico

```bash
curl -X PUT http://localhost:8080/topicos/1 \
  -H "Authorization: Bearer <token>" \
  -H "Content-Type: application/json" \
  -d '{
    "titulo":"Tópico actualizado",
    "mensaje":"Contenido actualizado"
  }'
```

### 5. Eliminar tópico

```bash
curl -X DELETE http://localhost:8080/topicos/1 \
  -H "Authorization: Bearer <token>"
```

## 📁 Estructura del Proyecto

```
src/
├── main/
│   ├── java/com/aluraLatam/ForoHub/
│   │   ├── ForoHubApplication.java          # Clase principal
│   │   ├── controller/
│   │   │   ├── AuthenticationController.java
│   │   │   ├── TopicoController.java
│   │   │   ├── RespuestaController.java
│   │   │   └── UsuarioController.java
│   │   ├── domain/
│   │   │   ├── usuario/
│   │   │   ├── topico/
│   │   │   ├── respuesta/
│   │   │   └── curso/
│   │   ├── service/
│   │   │   ├── TopicoService.java
│   │   │   ├── RespuestaService.java
│   │   │   └── AuthenticationService.java
│   │   └── config/
│   │       ├── SecurityConfiguration.java
│   │       ├── JWTAuthenticationFilter.java
│   │       └── TokenService.java
│   └── resources/
│       ├── application.properties
│       └── db/migration/
│           └── V1__Create_tables.sql
└── test/
    └── java/com/aluraLatam/ForoHub/
        └── ForoHubApplicationTests.java
```

## 🔒 Seguridad

- **JWT**: Tokens con expiración configurable (por defecto 1 hora)
- **BCrypt**: Contraseñas cifradas con salting
- **Stateless**: La aplicación no mantiene sesiones en el servidor
- **CORS**: Configurado según necesidades
- **CSRF**: Deshabilitado para API REST

## 👤 Usuario por Defecto

- **Username**: `admin`
- **Password**: `secret`
- **Rol**: ADMIN

## 🛠️ Desarrollo

### Agregar Nuevas Dependencias

```bash
./mvnw.cmd dependency:tree
```

### Ejecutar Pruebas

```bash
./mvnw.cmd test
```

### Generar Documentación

```bash
./mvnw.cmd javadoc:javadoc
```

## 📝 Migraciones de Base de Datos

Las migraciones se ejecutan automáticamente con Flyway. Los scripts SQL se encuentran en:

```
src/main/resources/db/migration/
```

## 🐛 Troubleshooting

### Puerto 8080 ya está en uso

```bash
# Windows - Terminar proceso en puerto 8080
taskkill /F /IM java.exe
```

### Error de conexión a base de datos

Verificar:
1. MySQL está corriendo
2. Credenciales en `application.properties`
3. Base de datos `forohub` existe

### Token inválido o expirado

Generar un nuevo token con `/auth/login`

## 🤝 Contribución

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📄 Licencia

Este proyecto está bajo la Licencia MIT - ver el archivo LICENSE para detalles.

## ✉️ Contacto

Proyecto de Alura Latam - ForoHub API

---

**Última actualización**: Marzo 2026
