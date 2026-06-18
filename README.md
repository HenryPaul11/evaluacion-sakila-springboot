# Sakila API REST

## Descripción

API REST desarrollada con Spring Boot que se conecta a la base de datos **Sakila** alojada en MySQL mediante WampServer. La aplicación expone endpoints para gestionar actores (CRUD completo) y consultar películas (solo lectura), aplicando una arquitectura organizada por capas.

## Objetivo

Desarrollar una API REST conectada a la base de datos Sakila, aplicando Spring Boot, Maven, JPA, arquitectura por capas, operaciones CRUD, consultas personalizadas, validaciones básicas y documentación mediante Swagger.

## Tecnologías utilizadas

- Java 17
- Spring Boot 3.3.0
- Spring Data JPA
- Spring Web
- Spring Boot Validation
- MySQL Connector/J
- Springdoc OpenAPI (Swagger UI) 2.5.0
- Maven
- WampServer (MySQL + phpMyAdmin)
- Git / GitHub

## Requisitos previos

- Java 17 o superior instalado
- Maven instalado
- WampServer activo con la base de datos **Sakila** cargada en MySQL
- Puerto 3306 disponible para MySQL
- Puerto 8080 disponible para la aplicación

## Configuración de la base de datos

La conexión se configura en el archivo:

```
src/main/resources/application.properties
```

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sakila?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
spring.datasource.username=root
spring.datasource.password=

spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8080
```

> Si el usuario `root` tiene contraseña, ingrésela en `spring.datasource.password`.  
> Se incluye `application-example.properties` como referencia sin credenciales reales.

## Instrucciones para ejecutar

1. Iniciar WampServer y verificar que MySQL esté activo.
2. Asegurarse de que la base de datos `sakila` esté cargada en MySQL.
3. Clonar el repositorio:
   ```bash
   git clone https://github.com/HenrySosapanta/evaluacion-sakila-springboot.git
   ```
4. Abrir el proyecto en el entorno de desarrollo.
5. Verificar las credenciales en `application.properties`.
6. Ejecutar la clase principal `SakilaApiApplication.java` o usar:
   ```bash
   mvn spring-boot:run
   ```
7. Acceder a Swagger UI en: `http://localhost:8080/swagger-ui/index.html`

## Estructura de paquetes

```
ec.edu.espe.sakilaapi
├── config          → Configuración de Swagger (SwaggerConfig)
├── controller      → Controladores REST (ActorController, FilmController)
├── entity          → Entidades JPA (Actor, Film)
├── exception       → Manejo de errores (GlobalExceptionHandler, ErrorResponse)
├── repository      → Interfaces JPA (ActorRepository, FilmRepository)
└── service         → Lógica de negocio (ActorService, FilmService)
```

## Endpoints de Actor

| Método | Endpoint                          | Función                        |
|--------|-----------------------------------|--------------------------------|
| GET    | /api/actores                      | Listar todos los actores       |
| GET    | /api/actores/{id}                 | Buscar actor por ID            |
| POST   | /api/actores                      | Registrar un nuevo actor       |
| PUT    | /api/actores/{id}                 | Actualizar un actor existente  |
| DELETE | /api/actores/{id}                 | Eliminar un actor              |
| GET    | /api/actores/buscar?apellido=     | Buscar actores por apellido    |

### Ejemplo de registro (POST /api/actores)

```json
{
  "firstName": "HENRY",
  "lastName": "SOSAPANTA"
}
```

### Ejemplo de actualización (PUT /api/actores/{id})

```json
{
  "firstName": "ENNER",
  "lastName": "VALENCIA"
}
```

### Ejemplo de validación fallida

```json
{
  "firstName": "",
  "lastName": "GOAT"
}
```

Respuesta esperada (400 Bad Request):

```json
{
  "mensaje": "El nombre del actor no puede estar vacío",
  "estado": 400
}
```

## Endpoints de Film

| Método | Endpoint                         | Función                         |
|--------|----------------------------------|---------------------------------|
| GET    | /api/peliculas                   | Listar todas las películas      |
| GET    | /api/peliculas/{id}              | Buscar película por ID          |
| GET    | /api/peliculas/buscar?titulo=    | Buscar películas por título     |

> Las operaciones sobre `film` son únicamente de consulta. No se permite insertar, actualizar ni eliminar películas.

## Dirección de Swagger

```
http://localhost:8080/swagger-ui/index.html
```

## Manejo de errores

La API retorna respuestas con el siguiente formato ante errores:

```json
{
  "mensaje": "El actor solicitado no existe",
  "estado": 404
}
```

| Situación                          | Código HTTP |
|------------------------------------|-------------|
| Actor o película no encontrado     | 404         |
| Nombre o apellido vacío            | 400         |
| Error inesperado del servidor      | 500         |

## Estudiante

**Henry Sosapanta**  
Carrera: Ingeniería en Tecnologías de la Información  
Universidad: ESPE  
Asignatura: Desarrollo de Aplicaciones  
