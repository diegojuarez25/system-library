-- Insertar libros de ejemplo
INSERT INTO libros (id, titulo, autor, isbn, editorial, anio_publicacion, categoria) VALUES
(seq_libros.NEXTVAL, 'Cien años de soledad', 'Gabriel García Márquez', '978-84-376-0494-7', 'Sudamericana', 1967, 'Literatura');

INSERT INTO libros (id, titulo, autor, isbn, editorial, anio_publicacion, categoria) VALUES
(seq_libros.NEXTVAL, 'El Quijote', 'Miguel de Cervantes', '978-84-376-0495-4', 'Planeta', 1605, 'Clásicos');

INSERT INTO libros (id, titulo, autor, isbn, editorial, anio_publicacion, categoria) VALUES
(seq_libros.NEXTVAL, 'Programación en Java', 'James Gosling', '978-84-376-0496-1', 'Pearson', 2020, 'Tecnología');

-- Insertar inventario
INSERT INTO inventario (id, libro_id, cantidad_total, cantidad_disponible, cantidad_prestada, ubicacion) VALUES
(seq_inventario.NEXTVAL, 1, 5, 3, 2, 'Estante A-1');

INSERT INTO inventario (id, libro_id, cantidad_total, cantidad_disponible, cantidad_prestada, ubicacion) VALUES
(seq_inventario.NEXTVAL, 2, 3, 3, 0, 'Estante A-2');

INSERT INTO inventario (id, libro_id, cantidad_total, cantidad_disponible, cantidad_prestada, ubicacion) VALUES
(seq_inventario.NEXTVAL, 3, 10, 8, 2, 'Estante B-1');

-- Insertar estudiantes
INSERT INTO estudiantes (id, codigo_estudiante, nombres, apellidos, email, telefono) VALUES
(seq_estudiantes.NEXTVAL, 'EST001', 'Juan Carlos', 'Pérez García', 'juan.perez@universidad.edu', '555-0101');

INSERT INTO estudiantes (id, codigo_estudiante, nombres, apellidos, email, telefono) VALUES
(seq_estudiantes.NEXTVAL, 'EST002', 'María Elena', 'González López', 'maria.gonzalez@universidad.edu', '555-0102');

INSERT INTO estudiantes (id, codigo_estudiante, nombres, apellidos, email, telefono) VALUES
(seq_estudiantes.NEXTVAL, 'EST003', 'Carlos Alberto', 'Rodríguez Martín', 'carlos.rodriguez@universidad.edu', '555-0103');

-- Insertar préstamos
INSERT INTO prestamos (id, libro_id, estudiante_id, fecha_devolucion_esperada, estado) VALUES
(seq_prestamos.NEXTVAL, 1, 1, SYSDATE + 15, 'ACTIVO');

INSERT INTO prestamos (id, libro_id, estudiante_id, fecha_devolucion_esperada, estado) VALUES
(seq_prestamos.NEXTVAL, 3, 2, SYSDATE + 15, 'ACTIVO');

COMMIT;
