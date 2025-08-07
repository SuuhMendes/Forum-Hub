
ALTER TABLE topico
ADD CONSTRAINT fk_topico_autor
FOREIGN KEY (autor) REFERENCES usuarios(id);

