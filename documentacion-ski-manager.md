# Ski Manager Web - Documentación del Proyecto

---

## 1. Nombre de la aplicación

**Ski Manager Web**

---

## 2. Versión

`1.0.0`

---

## 3. Integrantes

- Nombre, Apellido
- Nombre, Apellido

---

## 4. Contexto de la aplicación

### 4.1 El problema en el mundo real

La idea surgió pensando en cómo funcionan las escuelas de esquí. Tienen monitores (que aquí llamamos profesores) y alumnos, y alguien tiene que gestionar quién está asignado a quién, dar de alta nuevos alumnos, borrar los que ya no están, etc. Hoy en día muchas escuelas pequeñas siguen usando Excel o directamente papel para esto, lo cual es un poco desastre.

Lo que queríamos hacer era una API REST que permitiera hacer esa gestión de forma más organizada, que se pudiera consumir desde cualquier sitio: un frontend web, una app móvil, Postman para probar...

### 4.2 Aplicaciones que ya existen

- **Ski School Manager**: es una app móvil pero está más enfocada a reservas de clases, no a gestionar el personal internamente.
- **TeamSnap / SportEasy**: son herramientas para gestionar equipos deportivos en general, no están pensadas para escuelas de ski y no tienen API REST propia que puedas usar.
- **Moodle, Google Classroom**: son para gestión académica convencional, no tienen nada que ver con monitores de pista de esquí.

### 4.3 Por qué la nuestra es mejor (o al menos diferente)

Básicamente porque está hecha específicamente para este caso de uso y tiene cosas que las otras no ofrecen:

- API REST completa con CRUD para alumnos y profesores, lista para conectar con cualquier frontend.
- Arquitectura limpia por capas (Domain / Application / Infrastructure), así si mañana cambiamos la base de datos no hay que tocar la lógica de negocio.
- Swagger integrado: la documentación de la API se genera sola y se puede probar directamente desde el navegador.
- Autenticación con Spring Security y dos roles: USER y ADMIN.
- DevContainer para que cualquiera del equipo pueda arrancar el proyecto sin instalar nada en su máquina.
- Suite de tests automatizados para los casos de uso principales.

---

## 5. Casos de Uso

Los actores que interactúan con la app desde fuera son:

- **Cliente API**: cualquier usuario o aplicación que haga peticiones, tenga rol USER o ADMIN.
- **Administrador**: usuario con rol ADMIN, tiene acceso a más cosas.

| ID | Actor | Caso de Uso |
|----|-------|-------------|
| CU-01 | Cliente API | Listar todos los alumnos |
| CU-02 | Cliente API | Crear un nuevo alumno |
| CU-03 | Cliente API | Editar los datos de un alumno |
| CU-04 | Cliente API | Eliminar un alumno |
| CU-05 | Cliente API | Listar todos los profesores |
| CU-06 | Cliente API | Crear un nuevo profesor |
| CU-07 | Cliente API | Editar los datos de un profesor |
| CU-08 | Cliente API | Eliminar un profesor |
| CU-09 | Administrador | Acceder a la consola H2 (entorno dev) |
| CU-10 | Administrador | Ver la documentación en Swagger/OpenAPI |

---

## 6. Requisitos Funcionales y No Funcionales

### 6.1 Requisitos Funcionales

| ID | Descripción |
|----|-------------|
| RF-01 | El usuario se conecta a la API para ver el listado completo de alumnos. |
| RF-02 | El usuario se conecta para crear un alumno dando nombre, edad y profesor asignado. |
| RF-03 | El usuario se conecta para modificar el nombre o la edad de un alumno por su ID. |
| RF-04 | El usuario se conecta para borrar un alumno por su ID. |
| RF-05 | El usuario se conecta para ver el listado de profesores. |
| RF-06 | El usuario se conecta para crear un profesor con su nombre. |
| RF-07 | El usuario se conecta para cambiar el nombre de un profesor por su ID. |
| RF-08 | El usuario se conecta para borrar un profesor por su ID. |
| RF-09 | El sistema no permite crear alumnos con nombre vacío ni con espacios o saltos de línea. |
| RF-10 | El sistema no permite crear profesores con nombre vacío. |
| RF-11 | Al crear un alumno o profesor, el sistema guarda automáticamente la fecha y hora de creación. |

### 6.2 Requisitos No Funcionales

| ID | Descripción |
|----|-------------|
| RNF-01 | La API devuelve siempre JSON. |
| RNF-02 | Si hay errores de validación, la respuesta es un 400 con los campos que fallaron. |
| RNF-03 | Si no se encuentra un recurso, la respuesta es 404. |
| RNF-04 | Las contraseñas se guardan cifradas con BCrypt, nunca en texto plano. |
| RNF-05 | La app se puede desplegar con Docker usando la imagen de DockerHub. |
| RNF-06 | El entorno de desarrollo se puede reproducir con DevContainer. |
| RNF-07 | La documentación de la API está en `/swagger-ui.html`. |
| RNF-08 | En desarrollo la base de datos H2 es en memoria (se borra al parar); en producción se puede poner en archivo. |
| RNF-09 | CORS habilitado para que se pueda consumir desde cualquier origen. |
| RNF-10 | Antes de desplegar, todos los tests tienen que pasar. |

---

## 7. Diseño

### 7.1 GUI

Como es una API REST, no tiene interfaz gráfica como tal. Pero sí hay dos "vistas" que se pueden usar desde el navegador:

#### UI (Vistas)
- **Swagger UI** en `/swagger-ui.html`: se genera automáticamente con SpringDoc y te permite ver y probar todos los endpoints sin necesidad de Postman.
- **Consola H2** en `/h2-console`: solo disponible en el perfil `dev`, sirve para ver directamente las tablas de la base de datos.

#### UX (Usabilidad)
- Los errores de validación devuelven mensajes claros indicando qué campo está mal y por qué.
- Los códigos HTTP están bien usados: 201 cuando se crea algo, 204 cuando se borra, 404 cuando no existe, 400 cuando los datos son incorrectos.

#### IxD (Diseño de Interacción)
- El cliente manda peticiones HTTP con JSON en el body y recibe respuestas también en JSON.
- Cuando hay un error de validación, la respuesta es un mapa con el formato `"campo": "mensaje del error"`, lo que facilita mostrarlo en cualquier frontend.

#### Diagrama de Navegación

```
Cliente
  │
  ├─ GET    /alumnos          → Lista de alumnos
  ├─ POST   /alumnos          → Crear alumno
  ├─ PUT    /alumnos/{id}     → Editar alumno
  ├─ DELETE /alumnos/{id}     → Eliminar alumno
  │
  ├─ GET    /profesores       → Lista de profesores
  ├─ POST   /profesores       → Crear profesor
  ├─ PUT    /profesores/{id}  → Editar profesor
  ├─ DELETE /profesores/{id}  → Eliminar profesor
  │
  └─ GET    /swagger-ui.html  → Documentación interactiva
```

#### Reutilización
- Los mappers (`AlumnoMapper`, `ProfesorMapper`, `UserMapper`) son estáticos y se usan en varias capas para convertir entre dominio, entidad y DTO.
- `CRUDRepository<T, ID>` es una interfaz genérica que reutilizan todos los repositorios.
- `GlobalExceptionHandler` gestiona los errores de forma centralizada para todos los controladores.
- `CustomResponse` da un formato uniforme a las respuestas de error.

---

### 7.2 Arquitectura

#### Despliegue

```
┌──────────────────────────────────────────┐
│           Docker / Local                 │
│                                          │
│  ┌────────────────────────────────────┐  │
│  │   Spring Boot App (puerto 8080)    │  │
│  │                                    │  │
│  │  ┌──────────┐  ┌────────────────┐  │  │
│  │  │ REST API │  │  H2 Database   │  │  │
│  │  │ /alumnos │  │  (in-memory)   │  │  │
│  │  │/profesores│  └───────────────┘  │  │
│  │  └──────────┘                      │  │
│  └────────────────────────────────────┘  │
└──────────────────────────────────────────┘
         ↑
    Cliente HTTP (Postman / Navegador / Frontend)
```

La imagen Docker está publicada en DockerHub como `alboc03/ski:v1` y se puede levantar directamente con el `docker-compose.yml` del proyecto.

#### Componentes — Arquitectura Limpia

El proyecto sigue una arquitectura limpia dividida en 3 capas. La idea es que cada capa solo conoce a la de dentro, nunca hacia fuera:

```
ski/
├── domain/                  ← Lógica de negocio pura, sin dependencias externas
│   ├── model/               (Alumno, Profesor, AlumnoId, ProfesorId)
│   ├── repository/          (interfaces: AlumnoRepository, ProfesorRepository)
│   ├── error/               (excepciones propias del dominio)
│   └── Rol, Permiso, Usuario, UsuarioId
│
├── application/             ← Casos de uso, orquesta el dominio
│   ├── usecase/             (interfaces de los casos de uso)
│   ├── service/             (CreateAlumnoService, FindAlumnoService, etc.)
│   └── command/             (CreateAlumnoCommand, EditAlumnoCommand, etc.)
│
└── infraestructure/         ← Todo lo que toca el exterior (HTTP, BBDD, seguridad)
    ├── web/
    │   ├── rest/            (AlumnoController, ProfesorController)
    │   ├── dto/             (AlumnoRequest, AlumnoResponse, ProfesorRequest, ProfesorResponse)
    │   └── validation/      (NombradoAlumno, NombradoProfesor + validators)
    ├── db/
    │   ├── jpa/entity/      (AlumnoEntity, ProfesorEntity, UserEntity)
    │   ├── jpa/repository/  (AlumnoEntityJpaRepository, AlumnoJpaRepositoryImpl...)
    │   └── repository/mock/ (mocks para tests: AlumnoRepositoryMockImpl, etc.)
    ├── mapper/              (AlumnoMapper, ProfesorMapper, UserMapper)
    ├── security/            (UserAuth)
    └── config/              (SecurityConfig, AlumnoConfig, ProfesorConfig, OpenApiConfig)
```

---

### 7.3 Diseño de los servicios REST

#### Alumnos — `/alumnos`

| Método | URL | Qué hace | Body entrada | Respuesta | HTTP |
|--------|-----|----------|--------------|-----------|------|
| GET | `/alumnos` | Lista todos los alumnos | — | `List<AlumnoResponse>` | 200 |
| POST | `/alumnos` | Crea un alumno | `AlumnoRequest` | `AlumnoResponse` | 201, 400 |
| PUT | `/alumnos/{id}` | Actualiza un alumno | `AlumnoRequest` | `AlumnoResponse` | 200, 400, 404 |
| DELETE | `/alumnos/{id}` | Borra un alumno | — | — | 204, 404 |

#### Profesores — `/profesores`

| Método | URL | Qué hace | Body entrada | Respuesta | HTTP |
|--------|-----|----------|--------------|-----------|------|
| GET | `/profesores` | Lista todos los profesores | — | `List<ProfesorResponse>` | 200 |
| POST | `/profesores` | Crea un profesor | `ProfesorRequest` | `ProfesorResponse` | 201 |
| PUT | `/profesores/{id}` | Actualiza un profesor | `ProfesorRequest` | `ProfesorResponse` | 200, 404 |
| DELETE | `/profesores/{id}` | Borra un profesor | — | — | 204, 404 |

#### DTOs

**AlumnoRequest** (lo que mandas al crear/editar):
```json
{
  "nombre": "Juan Pérez",
  "edad": 20
}
```

**AlumnoResponse** (lo que devuelve la API):
```json
{
  "id": 23,
  "nombre": "Juan Pérez",
  "edad": 20,
  "createdAt": "2024-05-20T14:30:00",
  "profesor": 1
}
```

**ProfesorRequest**:
```json
{
  "nombre": "Carlos Martínez"
}
```

**ProfesorResponse**:
```json
{
  "id": 1,
  "nombre": "Carlos Martínez",
  "createdAt": "2024-05-20T10:00:00"
}
```

---

### 7.4 Base de Datos

Usamos **H2**, que es una base de datos embebida en Java. En modo dev va en memoria (se pierde al parar la app) y en producción se puede configurar para que guarde en archivo.

El esquema se carga desde `schema.sql` y los datos de prueba desde `data.sql`.

#### Diagrama E-R

```
┌──────────────────┐         ┌──────────────────────┐
│    PROFESORES    │         │       ALUMNOS        │
├──────────────────┤         ├──────────────────────┤
│ id (PK)          │◄────────│ id (PK)              │
│ nombre           │  1 : N  │ nombre               │
│ fecha_creacion   │         │ edad                 │
└──────────────────┘         │ fecha_creacion       │
                             │ profesor_id (FK)     │
                             └──────────────────────┘

┌──────────────────────────────┐
│           USUARIOS           │
├──────────────────────────────┤
│ id (PK)                      │
│ firstname                    │
│ lastname                     │
│ email                        │
│ password (cifrado BCrypt)    │
│ role (USER o ADMIN)          │
└──────────────────────────────┘
```

**Datos que se cargan al arrancar:**
- 5 profesores: Carlos Martínez, Laura Gómez, Javier Ruiz, Ana Torres, Miguel Fernández
- 12 alumnos repartidos entre los profesores
- 2 usuarios: uno con rol USER y otro con rol ADMIN

---

### 7.5 Paquetes, Interfaces y Clases principales

| Tipo | Nombre | Para qué sirve |
|------|--------|----------------|
| Interfaz | `CRUDRepository<T,ID>` | Contrato genérico de CRUD para cualquier repositorio |
| Interfaz | `AlumnoRepository` | Define cómo se accede a los datos de alumnos |
| Interfaz | `ProfesorRepository` | Define cómo se accede a los datos de profesores |
| Interfaz | `CreateAlumnoUseCase` | Contrato del caso de uso de crear alumno |
| Interfaz | `FindAlumnoUseCase` | Contrato del caso de uso de buscar alumnos |
| Clase | `AlumnoController` | Controlador REST de alumnos (con anotaciones Swagger) |
| Clase | `ProfesorController` | Controlador REST de profesores |
| Clase | `AlumnoJpaRepositoryImpl` | Implementación real con JPA del repositorio de alumnos |
| Clase | `AlumnoRepositoryMockImpl` | Implementación en memoria para los tests |
| Clase | `GlobalExceptionHandler` | Captura excepciones y devuelve respuestas de error uniformes |
| Enum | `Rol` | Define los roles: USER y ADMIN |
| Enum | `Permiso` | Permisos concretos por operación (read, create, update, delete) |
| Clase | `SecurityConfig` | Configura Spring Security y CORS |
| Clase | `UserAuth` | Implementa `UserDetails` para que Spring Security sepa quién es el usuario |

---

### 7.6 Plan de pruebas

Los tests están organizados de abajo hacia arriba: primero probamos lo más bajo (repositorios) y luego vamos subiendo hasta los controladores.

| Nivel | Clase de Test | Qué prueba |
|-------|---------------|------------|
| Repositorio Mock | `AlumnoRepositoryMockImplTest` | CRUD en memoria |
| Repositorio Mock | `ProfesorRepositoryMockImplTest` | CRUD en memoria |
| Repositorio JPA | `AlumnoEntityJpaRepositoryTest` | Acceso real a H2 |
| Repositorio JPA | `ProfesorEntityJpaRepositoryTest` | Acceso real a H2 |
| Servicio | `FindAlumnoServiceTest` | Lógica del servicio de búsqueda |
| Controlador | `AlumnoControllerTest` | Endpoints REST con MockMvc |
| Controlador | `ProfesorControllerTest` | Endpoints REST con MockMvc |
| Aplicación | `SkiApplicationTests` | Que el contexto de Spring arranca sin errores |

En los tests de controlador se comprueba que:
- El código HTTP de la respuesta es el correcto
- El cuerpo JSON tiene los datos esperados
- Si mandas datos inválidos, devuelve 400

---

## 8. Implementación

### 8.1 Entorno de Desarrollo

| Herramienta | Versión | Para qué |
|-------------|---------|----------|
| Java | 17 | Lenguaje principal |
| Spring Boot | 3.5.10 | Framework |
| Maven | 3.x (wrapper incluido) | Gestión del proyecto y dependencias |
| H2 | Runtime | Base de datos embebida |
| Lombok | Latest | Evitar escribir getters/setters/constructores a mano |
| Spring Security | (con Boot) | Autenticación y autorización |
| Spring Data JPA | (con Boot) | ORM para la base de datos |
| SpringDoc OpenAPI | 2.8.15 | Generar Swagger automáticamente |
| JUnit 5 | (con Boot Test) | Tests |
| Mockito | (con Boot Test) | Mocks en los tests |
| Docker | 20+ | Contenerización |
| VS Code | Latest | IDE usado |

**Lenguaje:** Java 17  
**Framework:** Spring Boot 3.5.x  
**Build:** Maven con el wrapper `mvnw` ya incluido en el repositorio  
**Control de versiones:** Git, con `.gitattributes` para normalizar saltos de línea entre Windows y Linux  

**Dependencias en el `pom.xml`:**
- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-validation`
- `spring-boot-starter-security`
- `spring-boot-starter-test` + `spring-security-test`
- `h2` (scope runtime)
- `lombok`
- `springdoc-openapi-starter-webmvc-ui:2.8.15`

#### EXTRA: DevContainer

El proyecto tiene un DevContainer configurado en `.devcontainer/devcontainer.json`. Básicamente es un contenedor de desarrollo que tiene todo lo necesario ya instalado: Java 17, Maven, Git y Node. Solo hay que abrirlo en VS Code con la extensión de Dev Containers y listo, sin instalar nada en local.

- **Imagen:** `julparper/alpine_node_mvn_git_jdk:v2`
- **Extensiones que instala automáticamente en VS Code:**
  - Spring Boot Tools y Spring Boot Dashboard
  - Oracle Java Extension Pack y Java Extension Pack
  - Lombok
  - Git Graph
  - Postman for VS Code
  - Markdown (Preview Enhanced, All in One, soporte Mermaid)
  - PlantUML
  - Thymeleaf snippets

Esto fue bastante útil porque todos teníamos el mismo entorno y no había el típico problema de "en mi máquina funciona".

---

### 8.2 Implantación / Puesta en producción

**Opción 1 — Con Docker Compose (la más fácil):**

```bash
docker-compose up -d
```

Levanta el contenedor `ski-container` con la imagen `alboc03/ski:v1` en el puerto 8080. La imagen está publicada en DockerHub.

**Opción 2 — En local con Maven:**

```bash
./mvnw spring-boot:run
```

**Opción 3 — Generar el JAR y ejecutarlo:**

```bash
./mvnw clean package
java -jar target/ski-1.0.0.jar
```

**Perfiles:**
- `dev` (por defecto): H2 en memoria, consola H2 activa, logs de SQL en consola.
- `prod`: sin consola H2, configuración más restrictiva.

Para arrancar en producción:
```bash
java -jar target/ski-1.0.0.jar --spring.profiles.active=prod
```

---

## 9. Capturas de la ejecución

![base de datos](imagenes/Screenshot%20from%202026-05-24%2016-07-31.png)

### Ejemplos de peticiones

**GET /alumnos** — devuelve la lista de alumnos:
```
HTTP 200 OK
Content-Type: application/json
```

**POST /alumnos** — crear un alumno:
```json
// Lo que mandamos
{ "nombre": "Ana García", "edad": 22 }

// Lo que nos devuelve (201 Created)
{ "id": 101, "nombre": "Ana García", "edad": 22, "createdAt": "...", "profesor": 0 }
```

**POST /alumnos con nombre vacío** — error de validación:
```json
// Respuesta 400 Bad Request
{ "nombre": "El nombre del alumno no puede estar vacío" }
```

**DELETE /alumnos/1** — borrar un alumno:
```
HTTP 204 No Content
```

### 9.1 Ejecución de los tests

```bash
./mvnw test
```

Si todo va bien, la salida acaba con algo así:
```
Tests run: X, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

---

## 10. Versiones de las herramientas utilizadas

| Herramienta | Versión |
|-------------|---------|
| Java JDK | 17 |
| Spring Boot | 3.5.10 |
| Maven | 3.x (wrapper) |
| SpringDoc OpenAPI | 2.8.15 |
| H2 Database | gestionada por Spring Boot |
| Lombok | gestionada por Spring Boot |
| JUnit | 5 (incluido en Spring Boot Test) |
| Docker | 20+ |
| VS Code | Latest |
| DevContainer Image | `julparper/alpine_node_mvn_git_jdk:v2` |
| Docker Image | `alboc03/ski:v1` |

---

## 11. Elementos destacables del desarrollo

### Cosas que no habíamos visto en clase

- **Arquitectura Limpia:** separar el proyecto en Domain, Application e Infrastructure es algo que da bastante trabajo al principio pero luego se agradece. Si cambias la base de datos, la lógica de negocio no se toca.

- **Command Pattern:** para desacoplar el controlador del servicio usamos objetos de comando (`CreateAlumnoCommand`, `EditAlumnoCommand`). El controlador no sabe qué hace el servicio por dentro, solo le pasa un comando.

- **Anotaciones de validación propias:** creamos `@NombradoAlumno` y `@NombradoProfesor` desde cero, con su propio `ConstraintValidator`. Básicamente comprueban que el nombre no tenga espacios ni saltos de línea. No es algo que hayamos visto en clase directamente.

- **Repositorios Mock intercambiables:** hicimos dos implementaciones del mismo repositorio: una con JPA (la real) y otra en memoria (para tests). Las dos implementan la misma interfaz, así que se pueden intercambiar sin cambiar nada más.

- **DevContainer:** mencionado antes, pero fue un punto diferencial que nos ahorró tiempo al configurar el entorno.

- **Imagen en DockerHub:** la app se puede desplegar directamente con `docker-compose up -d` sin compilar nada.

- **Swagger con anotaciones:** usamos `@Operation`, `@ApiResponse` y `@Schema` para que la documentación generada sea más descriptiva y útil.

### Problemas que nos encontramos

- Con Spring Security al principio bloqueaba todos los endpoints y no sabíamos por qué. Al final lo dejamos en `permitAll()` para desarrollo y lo dejamos preparado para configurar correctamente en producción.

- Hubo un conflicto entre la inicialización del esquema SQL y JPA porque Hibernate intentaba tocar la base de datos antes de que se cargara el `schema.sql`. La solución fue poner `ddl-auto=none` y `spring.jpa.defer-datasource-initialization=true`.

- Los errores de CORS al consumir la API desde el navegador. Lo resolvimos configurando `CorsConfigurationSource` en Spring Security.

---

## 12. Manual de usuario

### Lo que necesitas tener instalado

- **Docker** (si quieres la opción más rápida)
- **JDK 17 + Maven** (si prefieres arrancar en local)

### Arranque con Docker

```bash
# Tener el docker-compose.yml en la carpeta y ejecutar:
docker-compose up -d

# Para comprobar que está corriendo:
docker ps
```

La API estará en `http://localhost:8080`.

### Arranque en local

```bash
git clone <url-del-repositorio>
cd Ski-Manager-Web-feature
./mvnw spring-boot:run
o un entorno entorno de desarrollo integrado 
iniciado la api desde la clase SkiApplication.java
```

### Acceder a Swagger

Abre el navegador y ve a:
```
http://localhost:8080/swagger-ui.html
```

Desde ahí puedes ver todos los endpoints y probarlos directamente.

### Consola H2 (solo en dev)

```
http://localhost:8080/h2-console
JDBC URL: jdbc:h2:mem:testdb
User: sa
Password: (dejar vacío)
```

### Usuarios de prueba

| Email | Contraseña | Rol |
|-------|-----------|-----|
| user@a.com | user | USER |
| admin@a.com | admin | ADMIN |

---

## 13. Conclusiones

> *(A completar individualmente por cada integrante)*

---

## 14. Bibliografía

> *(A completar)*

---

## 15. Anexos

> *(A completar)*

---

*Versión `1.0.0` — Ski Manager Web*
