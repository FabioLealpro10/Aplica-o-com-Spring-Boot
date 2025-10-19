

-- Execulte uma por vez


-- Inserir dados na tabela professor
INSERT INTO professor (nome, matricula) VALUES
('Dr. João da Silva', 1001),
('Dra. Maria Oliveira', 1002),
('Prof. Carlos Pereira', 1003);



-- Inserir dados na tabela aluno
INSERT INTO aluno (nome, matricula) VALUES
('Pedro Souza', 2001),
('Ana Clara Lima', 2002),
('Lucas Martins', 2003),
('Mariana Costa', 2004);


-- Inserir dados na tabela disciplina
-- Note que o 'professor_ministrante' deve corresponder ao 'codigo' de um professor existente
INSERT INTO disciplina (nome, data_inicil, data_fim, professor_ministrante) VALUES
('Programação Orientada a Objetos', '2025-08-01', '2025-12-15', 1),
('Estruturas de Dados', '2025-08-01', '2025-12-15', 2),
('Banco de Dados', '2025-08-01', '2025-12-15', 3);



-- Inserir dados na tabela alunos_disciplinas
-- Relacionar Aluno 2001 (Pedro) com as disciplinas 1 (POO) e 2 (Estruturas de Dados)
INSERT INTO alunos_disciplinas (codigo_aluno, codigo_disciplina) VALUES
(1, 1),
(1, 2)
(2, 1),
(2, 3),
(3, 2);


-- Fabio Leal Pereira

