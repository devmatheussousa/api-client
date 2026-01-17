ALTER TABLE clientes
ADD COLUMN usuario_id BIGINT;

ALTER TABLE clientes
ADD CONSTRAINT fk_clientes_usuario
FOREIGN KEY (usuario_id)
REFERENCES usuarios (id)
ON DELETE SET NULL;

CREATE INDEX idx_clientes_usuario_id ON clientes (usuario_id);

COMMENT ON COLUMN clientes.usuario_id IS 'Identificador do usuário associado ao cliente';
