-- version: bloqueo optimista. Dos cambios simultaneos sobre el mismo tramite (papelera y cambio
-- de estado, por ejemplo) ya no se pisan: el segundo recibe 409.
ALTER TABLE tramite ADD (version NUMBER(10) DEFAULT 0 NOT NULL);

-- Una sola fila que se bloquea al admitir: contar el cupo y consumirlo queda en serie.
CREATE TABLE candado_cupo (id NUMBER(19) PRIMARY KEY);
INSERT INTO candado_cupo (id) VALUES (1);
