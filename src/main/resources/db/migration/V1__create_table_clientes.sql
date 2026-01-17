CREATE TABLE clientes(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_clientes_email UNIQUE (email)
);

CREATE INDEX idx_clientes_email ON clientes (email);


-- Comentário nas colunas (documentação no banco)
COMMENT ON TABLE clientes IS 'Tabela para armazenar informações dos clientes';
COMMENT ON COLUMN clientes.id IS 'Identificador único do cliente';
COMMENT ON COLUMN clientes.email IS 'Endereço de email do cliente (único)';
