-- Paginas que el Admin oculto a un rol, como "Funcionario:catalog,Auditor:audit".
-- Null = nada oculto (en Oracle el texto vacio es null).
ALTER TABLE regla_visibilidad ADD (paginas_ocultas VARCHAR2(500));
