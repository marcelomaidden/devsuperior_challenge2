INSERT INTO tb_participantes VALUES(1, 'José Silva', 'jose@gmail.com');
INSERT INTO tb_participantes VALUES(2, 'Tiago Faria', 'tiago@gmail.com');
INSERT INTO tb_participantes VALUES(3, 'Maria do Rosário', 'maria@gmail.com');
INSERT INTO tb_participantes VALUES(4, 'Teresa Silva', 'teresa@gmail.com');

INSERT INTO tb_categorias VALUES(1, 'Curso');
INSERT INTO tb_categorias VALUES(2, 'Oficina');

INSERT INTO tb_atividades
(id, nome, descricao, preco, categoria_id)
VALUES (
    1, 'Curso de HTML', 'Aprenda HTML de forma prática',
    80.00, 1
);

INSERT INTO tb_atividades
(id, nome, descricao, preco, categoria_id)
VALUES (
    2, 'Oficina de GitHub', 'Controle versões de seus projetos',
    50.00, 2
);

INSERT INTO tb_atividade_participante
(atividade_id, participante_id)
VALUES
(1, 1),
(1, 2),
(1, 3);

INSERT INTO tb_atividade_participante
(atividade_id, participante_id)
VALUES
(2, 1),
(2, 3),
(2, 4);


INSERT INTO tb_blocos
(inicio, fim, atividade_id)
VALUES
('2017-09-25 08:00:00', '2017-09-25 11:00:00', 1),
('2017-09-25 14:00:00', '2017-09-25 18:00:00', 2),
('2017-09-26 08:00:00', '2017-09-26 11:00:00', 2)