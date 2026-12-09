CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    email VARCHAR(160) NOT NULL UNIQUE,
    senha_hash VARCHAR(100) NOT NULL,
    perfil VARCHAR(20) NOT NULL,
    telefone VARCHAR(20),
    endereco VARCHAR(255),
    status VARCHAR(10) NOT NULL DEFAULT 'ATIVO',
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE categoria (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(80) NOT NULL,
    descricao VARCHAR(255),
    ordem INT NOT NULL DEFAULT 0,
    status VARCHAR(10) NOT NULL DEFAULT 'ATIVO',
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE prato (
    id BIGSERIAL PRIMARY KEY,
    categoria_id BIGINT NOT NULL REFERENCES categoria(id),
    nome VARCHAR(120) NOT NULL,
    descricao TEXT,
    foto_url VARCHAR(500),
    preco_venda NUMERIC(10,2) NOT NULL,
    tempo_preparo_min INT,
    status VARCHAR(10) NOT NULL DEFAULT 'INATIVO',
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE ingrediente (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(120) NOT NULL,
    sku VARCHAR(40) NOT NULL UNIQUE,
    unidade_padrao VARCHAR(5) NOT NULL,
    estoque_minimo NUMERIC(14,4) NOT NULL DEFAULT 0,
    custo_unitario NUMERIC(10,4) NOT NULL DEFAULT 0,
    status VARCHAR(10) NOT NULL DEFAULT 'ATIVO',
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE ficha_tecnica (
    id BIGSERIAL PRIMARY KEY,
    prato_id BIGINT NOT NULL UNIQUE REFERENCES prato(id),
    rendimento INT NOT NULL DEFAULT 1,
    modo_preparo TEXT,
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE ficha_tecnica_item (
    id BIGSERIAL PRIMARY KEY,
    ficha_tecnica_id BIGINT NOT NULL REFERENCES ficha_tecnica(id) ON DELETE CASCADE,
    ingrediente_id BIGINT NOT NULL REFERENCES ingrediente(id),
    quantidade NUMERIC(14,4) NOT NULL,
    unidade VARCHAR(5) NOT NULL,
    fator_correcao NUMERIC(5,2) NOT NULL DEFAULT 1.00
);

CREATE TABLE fornecedor (
    id BIGSERIAL PRIMARY KEY,
    razao_social VARCHAR(160) NOT NULL,
    cnpj VARCHAR(18) NOT NULL UNIQUE,
    telefone VARCHAR(20),
    email VARCHAR(160),
    status VARCHAR(10) NOT NULL DEFAULT 'ATIVO',
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE fornecedor_produto (
    id BIGSERIAL PRIMARY KEY,
    fornecedor_id BIGINT NOT NULL REFERENCES fornecedor(id),
    ingrediente_id BIGINT NOT NULL REFERENCES ingrediente(id),
    preco NUMERIC(10,4) NOT NULL,
    unidade_venda VARCHAR(10),
    UNIQUE (fornecedor_id, ingrediente_id)
);

CREATE TABLE pedido_compra (
    id BIGSERIAL PRIMARY KEY,
    fornecedor_id BIGINT NOT NULL REFERENCES fornecedor(id),
    status VARCHAR(12) NOT NULL DEFAULT 'RASCUNHO',
    valor_total NUMERIC(12,2) NOT NULL DEFAULT 0,
    usuario_id BIGINT NOT NULL REFERENCES usuario(id),
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE pedido_compra_item (
    id BIGSERIAL PRIMARY KEY,
    pedido_compra_id BIGINT NOT NULL REFERENCES pedido_compra(id) ON DELETE CASCADE,
    ingrediente_id BIGINT NOT NULL REFERENCES ingrediente(id),
    quantidade NUMERIC(14,4) NOT NULL,
    preco_unitario NUMERIC(10,4) NOT NULL,
    subtotal NUMERIC(12,2) NOT NULL
);

CREATE TABLE pedido (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT NOT NULL REFERENCES usuario(id),
    status VARCHAR(15) NOT NULL DEFAULT 'RECEBIDO',
    valor_total NUMERIC(12,2) NOT NULL,
    endereco_entrega VARCHAR(255) NOT NULL,
    observacoes VARCHAR(500),
    motivo_cancelamento VARCHAR(255),
    created_at TIMESTAMP NOT NULL DEFAULT now(),
    updated_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE TABLE pedido_item (
    id BIGSERIAL PRIMARY KEY,
    pedido_id BIGINT NOT NULL REFERENCES pedido(id) ON DELETE CASCADE,
    prato_id BIGINT NOT NULL REFERENCES prato(id),
    quantidade INT NOT NULL,
    preco_unitario NUMERIC(10,2) NOT NULL,
    observacoes VARCHAR(255)
);

CREATE TABLE estoque_movimentacao (
    id BIGSERIAL PRIMARY KEY,
    ingrediente_id BIGINT NOT NULL REFERENCES ingrediente(id),
    tipo VARCHAR(10) NOT NULL,
    quantidade NUMERIC(14,4) NOT NULL,
    motivo VARCHAR(15) NOT NULL,
    lote VARCHAR(40),
    validade DATE,
    custo_unitario NUMERIC(10,4),
    pedido_compra_id BIGINT REFERENCES pedido_compra(id),
    pedido_id BIGINT REFERENCES pedido(id),
    usuario_id BIGINT NOT NULL REFERENCES usuario(id),
    created_at TIMESTAMP NOT NULL DEFAULT now()
);

CREATE INDEX idx_prato_status ON prato(status);
CREATE INDEX idx_pedido_cliente ON pedido(cliente_id);
CREATE INDEX idx_pedido_status ON pedido(status);
CREATE INDEX idx_mov_ingrediente ON estoque_movimentacao(ingrediente_id);
