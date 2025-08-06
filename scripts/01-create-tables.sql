-- Crear secuencias
CREATE SEQUENCE seq_libros START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_estudiantes START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_prestamos START WITH 1 INCREMENT BY 1;
CREATE SEQUENCE seq_inventario START WITH 1 INCREMENT BY 1;

-- Tabla LIBROS
CREATE TABLE libros (
    id NUMBER PRIMARY KEY,
    titulo VARCHAR2(200) NOT NULL,
    autor VARCHAR2(150) NOT NULL,
    isbn VARCHAR2(20) UNIQUE,
    editorial VARCHAR2(100),
    anio_publicacion NUMBER(4),
    categoria VARCHAR2(50),
    fecha_registro DATE DEFAULT SYSDATE
);

-- Tabla INVENTARIO
CREATE TABLE inventario (
    id NUMBER PRIMARY KEY,
    libro_id NUMBER NOT NULL,
    cantidad_total NUMBER DEFAULT 0,
    cantidad_disponible NUMBER DEFAULT 0,
    cantidad_prestada NUMBER DEFAULT 0,
    ubicacion VARCHAR2(100),
    CONSTRAINT fk_inventario_libro FOREIGN KEY (libro_id) REFERENCES libros(id),
    CONSTRAINT chk_cantidades CHECK (cantidad_total = cantidad_disponible + cantidad_prestada)
);

-- Tabla ESTUDIANTES
CREATE TABLE estudiantes (
    id NUMBER PRIMARY KEY,
    codigo_estudiante VARCHAR2(20) UNIQUE NOT NULL,
    nombres VARCHAR2(100) NOT NULL,
    apellidos VARCHAR2(100) NOT NULL,
    email VARCHAR2(100) UNIQUE,
    telefono VARCHAR2(20),
    fecha_registro DATE DEFAULT SYSDATE
);

-- Tabla PRESTAMOS
CREATE TABLE prestamos (
    id NUMBER PRIMARY KEY,
    libro_id NUMBER NOT NULL,
    estudiante_id NUMBER NOT NULL,
    fecha_prestamo DATE DEFAULT SYSDATE,
    fecha_devolucion_esperada DATE NOT NULL,
    fecha_devolucion_real DATE,
    estado VARCHAR2(20) DEFAULT 'ACTIVO',
    observaciones VARCHAR2(500),
    CONSTRAINT fk_prestamo_libro FOREIGN KEY (libro_id) REFERENCES libros(id),
    CONSTRAINT fk_prestamo_estudiante FOREIGN KEY (estudiante_id) REFERENCES estudiantes(id),
    CONSTRAINT chk_estado CHECK (estado IN ('ACTIVO', 'DEVUELTO', 'VENCIDO'))
);

-- Índices para mejorar rendimiento
CREATE INDEX idx_libros_titulo ON libros(titulo);
CREATE INDEX idx_libros_autor ON libros(autor);
CREATE INDEX idx_estudiantes_codigo ON estudiantes(codigo_estudiante);
CREATE INDEX idx_prestamos_estado ON prestamos(estado);
CREATE INDEX idx_prestamos_fecha ON prestamos(fecha_prestamo);
