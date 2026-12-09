-- Admin (senha: senha123, BCrypt)
INSERT INTO usuario (nome, email, senha_hash, perfil, status)
VALUES ('Administrador', 'admin@email.com', '$2a$10$KoZr9gW6izIW6oBE.mikdupGqBeuIpI.NzOEoxL67eIgk8JRwNPX6', 'ADMIN', 'ATIVO');

INSERT INTO categoria (nome, descricao, ordem) VALUES
 ('Lanches', 'Hambúrgueres e sanduíches', 1),
 ('Porções', 'Acompanhamentos', 2),
 ('Açaí', 'Açaí na tigela', 3),
 ('Bebidas', 'Refrigerantes e sucos', 4);

INSERT INTO ingrediente (nome, sku, unidade_padrao, estoque_minimo, custo_unitario) VALUES
 ('Blend bovino',     'BLEND-BOV',  'G',  2000, 0.0450),
 ('Pão brioche',      'PAO-BRIO',   'UN', 20,   2.8000),
 ('Queijo cheddar',   'QJ-CHED',    'G',  1000, 0.0650),
 ('Alface',           'ALFACE',     'G',  1000, 0.0120),
 ('Tomate',           'TOMATE',     'G',  1000, 0.0080),
 ('Molho especial',   'MOLHO-ESP',  'ML', 1000, 0.0320),
 ('Frango empanado',  'FRANGO-EMP', 'G',  2000, 0.0280),
 ('Batata congelada', 'BATATA',     'G',  3000, 0.0060),
 ('Polpa de açaí',    'ACAI',       'G',  3000, 0.0220),
 ('Banana',           'BANANA',     'G',  1000, 0.0070),
 ('Granola',          'GRANOLA',    'G',  500,  0.0200),
 ('Leite condensado', 'LEITE-COND', 'G',  500,  0.0180),
 ('Refrigerante lata','REFRI-LATA', 'UN', 24,   3.2000);

INSERT INTO prato (categoria_id, nome, descricao, foto_url, preco_venda, tempo_preparo_min, status)
SELECT c.id, v.nome, v.descricao, v.foto, v.preco, v.tempo, 'ATIVO'
FROM (VALUES
 ('Lanches', 'Hambúrguer Artesanal', 'Blend bovino de 180g, queijo cheddar, alface, tomate e molho especial no pão brioche.', 'https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=600', 39.90, 20),
 ('Lanches', 'Chicken Crispy', 'Frango empanado crocante, alface e molho especial no pão brioche.', 'https://images.unsplash.com/photo-1606755962773-d324e0a13086?w=600', 32.90, 18),
 ('Porções', 'Batata Frita', 'Porção de 300g de batata frita sequinha e crocante.', 'https://images.unsplash.com/photo-1573080496219-bb080dd4f877?w=600', 22.90, 12),
 ('Açaí',    'Açaí 500ml', 'Açaí cremoso com banana, granola e leite condensado.', 'https://images.unsplash.com/photo-1590301157890-4810ed352733?w=600', 29.90, 8),
 ('Bebidas', 'Refrigerante Lata', 'Refrigerante gelado 350ml.', 'https://images.unsplash.com/photo-1622483767028-3f66f32aef97?w=600', 9.00, 2)
) AS v(cat, nome, descricao, foto, preco, tempo)
JOIN categoria c ON c.nome = v.cat;

INSERT INTO ficha_tecnica (prato_id, rendimento, modo_preparo)
SELECT p.id, 1, v.modo
FROM (VALUES
 ('Hambúrguer Artesanal', '1. Grelhe o blend por 4 min de cada lado. 2. Toste o pão. 3. Monte com queijo, alface, tomate e molho.'),
 ('Chicken Crispy',       '1. Frite o frango a 180°C por 6 min. 2. Toste o pão. 3. Monte com alface e molho.'),
 ('Batata Frita',         '1. Frite a batata a 180°C por 5 min. 2. Escorra e tempere com sal.'),
 ('Açaí 500ml',           '1. Bata a polpa até ficar cremosa. 2. Sirva com banana, granola e leite condensado.'),
 ('Refrigerante Lata',    '1. Manter refrigerado até a entrega.')
) AS v(prato, modo)
JOIN prato p ON p.nome = v.prato;

INSERT INTO ficha_tecnica_item (ficha_tecnica_id, ingrediente_id, quantidade, unidade, fator_correcao)
SELECT ft.id, i.id, v.qtd, v.un, v.fc
FROM (VALUES
 ('Hambúrguer Artesanal', 'BLEND-BOV',  180, 'G',  1.00),
 ('Hambúrguer Artesanal', 'PAO-BRIO',   1,   'UN', 1.00),
 ('Hambúrguer Artesanal', 'QJ-CHED',    40,  'G',  1.00),
 ('Hambúrguer Artesanal', 'ALFACE',     30,  'G',  1.40),
 ('Hambúrguer Artesanal', 'TOMATE',     50,  'G',  1.25),
 ('Hambúrguer Artesanal', 'MOLHO-ESP',  25,  'ML', 1.00),
 ('Chicken Crispy',       'FRANGO-EMP', 150, 'G',  1.00),
 ('Chicken Crispy',       'PAO-BRIO',   1,   'UN', 1.00),
 ('Chicken Crispy',       'ALFACE',     30,  'G',  1.40),
 ('Chicken Crispy',       'MOLHO-ESP',  25,  'ML', 1.00),
 ('Batata Frita',         'BATATA',     300, 'G',  1.15),
 ('Açaí 500ml',           'ACAI',       300, 'G',  1.00),
 ('Açaí 500ml',           'BANANA',     60,  'G',  1.30),
 ('Açaí 500ml',           'GRANOLA',    40,  'G',  1.00),
 ('Açaí 500ml',           'LEITE-COND', 30,  'G',  1.00),
 ('Refrigerante Lata',    'REFRI-LATA', 1,   'UN', 1.00)
) AS v(prato, sku, qtd, un, fc)
JOIN prato p ON p.nome = v.prato
JOIN ficha_tecnica ft ON ft.prato_id = p.id
JOIN ingrediente i ON i.sku = v.sku;

-- Estoque inicial (entrada de ajuste feita pelo admin)
INSERT INTO estoque_movimentacao (ingrediente_id, tipo, quantidade, motivo, lote, validade, custo_unitario, usuario_id)
SELECT i.id, 'ENTRADA',
       CASE WHEN i.unidade_padrao = 'UN' THEN 100 ELSE 20000 END,
       'AJUSTE', 'LOTE-INICIAL', CURRENT_DATE + 60, i.custo_unitario,
       (SELECT id FROM usuario WHERE email = 'admin@email.com')
FROM ingrediente i;
