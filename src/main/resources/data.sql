INSERT INTO CATEGORIA (nome, ativo) VALUES ('Roupas', true);

INSERT INTO PRODUTO (nome, preco, descricao, qtd_estoque) VALUES('Calça Jeans Azul', 120.00, 'Calça Jeans Masculina Azul', 10);

INSERT INTO PRODUTO_CATEGORIAS (categorias_id, produtos_id) VALUES (1, 1);

INSERT INTO CLIENTE(id, cpf, nome, telefone, logradouro, bairro, cidade, estado, cep) values (1, '00000000', 'Cliente Teste 1', '4124142', 'Rua das Palmeiras', 'Jd das Palmeiras', 'Xique-Xique', 'BA', '214214-231');

INSERT INTO USUARIO values (1, 1, 'teste@teste.com.br', '$2a$12$gkpW3B6VvgnBzD2LH3Fxe.WV7L19eCev0s5yhqZ2U35JDa2.j4qCa');