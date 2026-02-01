-- Usuarios
INSERT INTO usuarios (nombre, email, password) VALUES ('Juan Pérez', 'juan@email.com', '$2a$10$Y50UaMFOxteibQEYZeMC2unU/qLAtG/1P0.m6m5F3d4gX1pM6o2K.');
INSERT INTO usuarios (nombre, email, password) VALUES ('Maria Garcia', 'maria@email.com', '$2a$10$Y50UaMFOxteibQEYZeMC2unU/qLAtG/1P0.m6m5F3d4gX1pM6o2K.');
INSERT INTO usuarios (nombre, email, password) VALUES ('Lucio Vita', 'luciomartinvita@gmail.com', '$2a$10$Y50UaMFOxteibQEYZeMC2unU/qLAtG/1P0.m6m5F3d4gX1pM6o2K.');

-- Tópicos
INSERT INTO topicos (titulo, mensaje, fecha_creacion, estado, usuario_id, curso) VALUES ('¿Cómo usar Spring Security?', 'Tengo dudas sobre cómo implementar autenticación con JWT', '2024-01-28 10:30:00', 'ABIERTO', 1, 'Spring Boot');
INSERT INTO topicos (titulo, mensaje, fecha_creacion, estado, usuario_id, curso) VALUES ('Error en JPA', 'No se puede conectar a la base de datos H2', '2024-01-28 11:00:00', 'ABIERTO', 2, 'JPA Hibernate');
INSERT INTO topicos (titulo, mensaje, fecha_creacion, estado, usuario_id, curso) VALUES ('Duda Java Streams', '¿Cómo filtrar una lista de objetos?', '2024-01-28 12:00:00', 'ABIERTO', 3, 'Java Funcional');
