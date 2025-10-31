# Proyecto Keralty - Backend Spring Boot

## Descripcion
API REST desarrollada en Spring Boot para el manejo de usuarios y estudios, implementando autenticacion JWT y base de datos MySQL.

## Tecnologias Utilizadas
- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- Spring Security
- MySQL 8.0+
- JWT (JSON Web Tokens)
- Maven

## Configuracion de Base de Datos

### Requisitos
- MySQL Server 8.0 o superior (Aiven Cloud)
- Host: `mysql-franquicia-santiago-4acf.b.aivencloud.com`
- Puerto: `27518`
- Base de datos: `spring_crawler`
- Usuario: `avnadmin`

### Instalacion
1. La aplicacion se conecta automaticamente a la base de datos en la nube
2. Las tablas se crean automaticamente con JPA/Hibernate

## Endpoints de la API

### Autenticacion
- **POST** `/api/auth/login` - Iniciar sesion

### Usuarios
- **POST** `/api/usuarios/registro` - Registrar usuario (público)
- **GET** `/api/usuarios/{id}` - Consultar usuario (requiere token)

### Estudios
- **POST** `/api/estudios/registro` - Registrar estudio (requiere token)
- **GET** `/api/estudios/usuario/{usuarioId}` - Consultar estudios por usuario (requiere token)

## Funcionalidades Implementadas

###  Registrar Usuario
- Validacion de datos obligatorios
- Verificacion de email y documento unicos
- Encriptacion de contrasena con BCrypt

###  Consultar Usuario
- Busqueda por ID
- Protegido con autenticacion JWT

###  Registrar Estudios por Usuario
- Calculo automatico de horas (3 horas por dia habil)
- Validacion de fechas
- Protegido con autenticacion JWT

###  Consultar Estudios por Usuario
- Listado de estudios por usuario
- Protegido con autenticacion JWT

###  Login de Usuario (Opcional)
- Autenticacion con JWT
- Validacion de credenciales
- Mensaje de error personalizado: "No se encuentra sesion valida para la consulta"

## Reglas de Negocio

### Calculo de Horas
El campo `horas` se calcula automaticamente:
- 3 horas por dia de estudio
- Solo se cuentan dias habiles (lunes a viernes)
- Se calcula entre `fecha_inicio` y `fecha_fin` (inclusivo)

## Ejecucion del Proyecto

### Compilar
```bash
mvn clean compile
```

### Ejecutar Tests
```bash
mvn test
```

### Ejecutar
```bash
mvn spring-boot:run
```

### Generar JAR
```bash
mvn clean package
```

El JAR se genera en `target/Keralty-app-0.0.1-SNAPSHOT.jar`

### Ejecutar JAR
```bash
java -jar target/Keralty-app-0.0.1-SNAPSHOT.jar
```

## Documentacion API (Swagger)

Una vez ejecutada la aplicacion, la documentacion interactiva estara disponible en:
- **Swagger UI**: http://localhost:8080/swagger-ui/index.html
- **API Docs**: http://localhost:8080/v3/api-docs

## Ejemplos de Uso

### 1. Registrar Usuario
```json
POST /api/usuarios/registro
{
  "nombre": "Juan",
  "apellido": "Pérez",
  "documento": "12345678",
  "fechaNacimiento": "1990-05-15",
  "email": "juan@email.com",
  "password": "123456"
}
```

### 2. Login
```json
POST /api/auth/login
{
  "email": "juan@email.com",
  "password": "123456"
}
```

### 3. Registrar Estudio
```json
POST /api/estudios/registro
Headers: Authorization: Bearer {token}
{
  "nombre": "Curso de Java",
  "fechaInicio": "2024-01-15",
  "fechaFin": "2024-01-19",
  "usuarioId": 1
}
```

## Tests Implementados

### Tests de Servicios
- **UsuarioServiceTest**: Tests unitarios para registro, consulta y validacion de usuarios
- **EstudioServiceTest**: Tests unitarios para registro y consulta de estudios

### Tests de Controladores
- **AuthControllerTest**: Tests de integracion para autenticacion
- **UsuarioControllerTest**: Tests de integracion para endpoints de usuarios
- **EstudioControllerTest**: Tests de integracion para endpoints de estudios



## Autor
Santiago Vela