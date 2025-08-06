# Sistema de Biblioteca

Sistema completo de gestión de biblioteca desarrollado con Spring Boot, MyBatis, Oracle Database, Angular y Bootstrap.

## Características

- **Control del catálogo de libros**: Gestión completa de libros con información detallada
- **Control del inventario**: Seguimiento de cantidades disponibles y prestadas
- **Control de préstamos**: Gestión de préstamos a estudiantes con fechas y estados
- **Interfaz web moderna**: Frontend desarrollado con Angular y Bootstrap
- **API REST**: Backend robusto con Spring Boot y MyBatis
- **Base de datos Oracle**: Almacenamiento confiable y escalable

## Tecnologías Utilizadas

### Backend
- Java 8
- Spring Boot 2.7.18
- MyBatis 2.3.1
- Oracle Database
- Maven

### Frontend
- Angular 15
- Bootstrap 5
- TypeScript
- RxJS

## Arquitectura

El sistema sigue una arquitectura de 3 capas:

1. **Capa de Presentación**: Angular + Bootstrap
2. **Capa de Lógica de Negocio**: Spring Boot + MyBatis
3. **Capa de Datos**: Oracle Database

## Instalación y Configuración

### Prerrequisitos

- Java 8 o superior
- Node.js 16 o superior
- Oracle Database 11g o superior
- Maven 3.6 o superior
- Angular CLI

### Base de Datos

1. Crear un usuario en Oracle Database:
\`\`\`sql
CREATE USER biblioteca IDENTIFIED BY biblioteca123;
GRANT CONNECT, RESOURCE TO biblioteca;
GRANT CREATE SESSION TO biblioteca;
\`\`\`

2. Ejecutar los scripts SQL en el siguiente orden:
   - `scripts/01-create-tables.sql`
   - `scripts/02-insert-sample-data.sql`

### Backend

1. Navegar al directorio backend:
\`\`\`bash
cd backend
\`\`\`

2. Configurar la conexión a la base de datos en `application.properties`

3. Compilar y ejecutar:
\`\`\`bash
mvn clean install
mvn spring-boot:run
\`\`\`

El backend estará disponible en `http://localhost:8080/api`

### Frontend

1. Navegar al directorio frontend:
\`\`\`bash
cd frontend
\`\`\`

2. Instalar dependencias:
\`\`\`bash
npm install
\`\`\`

3. Ejecutar la aplicación:
\`\`\`bash
ng serve
\`\`\`

El frontend estará disponible en `http://localhost:4200`

## Funcionalidades

### Gestión de Libros
- Listar todos los libros con información de inventario
- Buscar libros por título, autor o categoría
- Agregar nuevos libros al catálogo
- Editar información de libros existentes
- Eliminar libros (solo si no tienen préstamos activos)
- Actualizar inventario (cantidad total y ubicación)

### Gestión de Préstamos
- Crear nuevos préstamos
- Listar préstamos con filtros por estado
- Devolver libros prestados
- Identificar préstamos vencidos
- Marcar préstamos como vencidos

### Dashboard
- Estadísticas generales del sistema
- Libros recientes agregados
- Préstamos vencidos pendientes
- Acciones rápidas

## API Endpoints

### Libros
- `GET /api/libros` - Obtener todos los libros
- `GET /api/libros/{id}` - Obtener libro por ID
- `GET /api/libros/buscar/titulo?titulo={titulo}` - Buscar por título
- `GET /api/libros/buscar/autor?autor={autor}` - Buscar por autor
- `POST /api/libros` - Crear nuevo libro
- `PUT /api/libros/{id}` - Actualizar libro
- `DELETE /api/libros/{id}` - Eliminar libro
- `PUT /api/libros/{id}/inventario` - Actualizar inventario

### Préstamos
- `GET /api/prestamos` - Obtener todos los préstamos
- `GET /api/prestamos/{id}` - Obtener préstamo por ID
- `GET /api/prestamos/activos` - Obtener préstamos activos
- `GET /api/prestamos/vencidos` - Obtener préstamos vencidos
- `POST /api/prestamos` - Crear nuevo préstamo
- `POST /api/prestamos/devolver` - Devolver libro
- `PUT /api/prestamos/{id}/marcar-vencido` - Marcar como vencido

## Modelo de Datos

### Tablas Principales
- **LIBROS**: Información del catálogo de libros
- **INVENTARIO**: Control de cantidades y ubicación
- **ESTUDIANTES**: Información de estudiantes
- **PRESTAMOS**: Registro de préstamos y devoluciones

## Contribución

1. Fork el proyecto
2. Crear una rama para la nueva funcionalidad
3. Realizar los cambios necesarios
4. Enviar un pull request

## Licencia

Este proyecto está bajo la Licencia MIT.
