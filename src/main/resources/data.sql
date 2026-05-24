-- ============================================
-- 1. INSERTAR PROFESORES
-- ============================================

INSERT INTO PROFESORES (id, nombre, fecha_creacion) VALUES 
(1, 'Carlos Martínez', NOW()),
(2, 'Laura Gómez', NOW()),
(3, 'Javier Ruiz', NOW()),
(4, 'Ana Torres', NOW()),
(5, 'Miguel Fernández', NOW());

-- ============================================
-- 2. INSERTAR ALUMNOS (con edad en vez de email)
-- ============================================

INSERT INTO ALUMNOS (nombre, edad, fecha_creacion, profesor_id) VALUES 
('Sergio López', 21, NOW(), 1),
('Marta Sánchez', 19, NOW(), 1),
('David Romero', 22, NOW(), 1),

('Lucía Herrera', 20, NOW(), 2),
('Álvaro Castro', 23, NOW(), 2),
('Paula Medina', 18, NOW(), 2),

('Daniel Ortega', 24, NOW(), 3),
('Elena Navarro', 21, NOW(), 3),

('Irene Molina', 20, NOW(), 4),
('Hugo Delgado', 22, NOW(), 4),

('Raúl Vidal', 19, NOW(), 5),
('Claudia Reyes', 23, NOW(), 5);

INSERT INTO USUARIOS (id, firstname, lastname, email, password, role ) VALUES 
(1,'user', 'user', 'user@a.com', '$2a$12$PB6GwcJCu44g/T895VObduyyMGsX.Rl/QN0kU/IY0l9HOPokGJBpe', 'USER'),
(2,'admin', 'admin', 'admin@a.com', '$2a$12$crH/Tuxn/3in7inhgLzoiOTfaXm2sLQy5alm0pwlBXu2z./MzwTMW', 'ADMIN');