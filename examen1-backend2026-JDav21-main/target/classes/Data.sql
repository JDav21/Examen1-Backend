USE IF4101_Examen1_PedidosC20973
GO

INSERT INTO Categoria (cod_categoria, descripcion)
VALUES
(1, 'Electrónica'),
(2, 'Hogar'),
(3, 'Ropa'),
(4, 'Deportes'),
(5, 'Alimentos');

INSERT INTO Cliente (id_cliente, nombre, apellidos, direccion_envio, pais)
VALUES
(1, 'Josue', 'Vargas', 'Concepcion de Cartago', 'Costa Rica'),
(2, 'Maria', 'Lopez', 'San Jose Centro', 'Costa Rica'),
(3, 'Carlos', 'Jimenez', 'Heredia Centro', 'Costa Rica'),
(4, 'Ana', 'Rodriguez', 'Alajuela Centro', 'Costa Rica'),
(5, 'Pedro', 'Mora', 'Cartago Centro', 'Costa Rica');

INSERT INTO Producto (id_producto, nombre_producto, precio, cod_categoria, existencias)
VALUES
(1, 'Laptop Lenovo', 450000, 1, 10),
(2, 'Mouse Logitech', 15000, 1, 50),
(3, 'Silla Oficina', 85000, 2, 15),
(4, 'Camisa Deportiva', 12000, 3, 30),
(5, 'Balon Futbol', 18000, 4, 20),
(6, 'Proteina Whey', 35000, 5, 25),
(7, 'Monitor Samsung', 95000, 1, 12),
(8, 'Teclado Mecánico', 30000, 1, 18);

INSERT INTO Orden (id_orden, fecha_orden, direccion_envio, id_cliente)
VALUES
(1001, '2026-05-10', 'Concepcion de Cartago', 1),
(1002, '2026-05-11', 'San Jose Centro', 2),
(1003, '2026-05-12', 'Heredia Centro', 3),
(1004, '2026-05-13', 'Alajuela Centro', 4),
(1005, '2026-05-14', 'Cartago Centro', 5);

INSERT INTO DetalleOrden (cantidad, subtotal, id_producto, id_orden)
VALUES
(1, 450000, 1, 1001),
(2, 30000, 2, 1001),

(1, 85000, 3, 1002),
(1, 12000, 4, 1002),

(2, 36000, 5, 1003),
(1, 95000, 7, 1003),

(1, 35000, 6, 1004),
(1, 30000, 8, 1004),

(1, 15000, 2, 1005),
(1, 12000, 4, 1005);