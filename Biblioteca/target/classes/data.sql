-- Dados de teste (idempotente: so insere se o titulo ainda nao existir).

INSERT INTO livro (titulo, autor, ano_lancamento, sinopse, numero_paginas, quantidade_disponivel)
SELECT 'Dom Casmurro', 'Machado de Assis', 1899, 'Bentinho narra sua vida e o ciume por Capitu.', 256, 5
WHERE NOT EXISTS (SELECT 1 FROM livro WHERE titulo = 'Dom Casmurro');

INSERT INTO livro (titulo, autor, ano_lancamento, sinopse, numero_paginas, quantidade_disponivel)
SELECT 'O Cortico', 'Aluisio Azevedo', 1890, 'Retrato naturalista da vida em um cortico carioca.', 320, 3
WHERE NOT EXISTS (SELECT 1 FROM livro WHERE titulo = 'O Cortico');

INSERT INTO livro (titulo, autor, ano_lancamento, sinopse, numero_paginas, quantidade_disponivel)
SELECT 'Capitaes da Areia', 'Jorge Amado', 1937, 'A vida de meninos de rua em Salvador.', 280, 4
WHERE NOT EXISTS (SELECT 1 FROM livro WHERE titulo = 'Capitaes da Areia');
