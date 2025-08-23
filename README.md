# poo_trabalho_jdbc

## Equipe

| Equipe   | Email    |
|----------|----------|
| Aluno Igor  | Email igor.lopes@univille.br |
| Aluno Denis  | Email denis.crusado@univille.br  |
| Aluno Caio  | Email caio.grubba@univille.br |

## Configurações

| Item           | Valor     |
|----------------|-----------|
| Banco de Dados | PostgreSQL|


## Diagrama de classe da UML

## Diagrama MER

## Instruções SQL

Criação do database e tabelas.
```SQL
create database  gestao_imobiliaria;


-- tabelas 

CREATE TABLE IMOVEL (
    id_imovel SERIAL PRIMARY KEY,
    tipo VARCHAR(100) NOT null,
    descricao TEXT,
    regiao VARCHAR(255) NOT null,
    endereco VARCHAR(255) NOT null,
    area_m2 NUMERIC(6, 2) not NULL,
    data_criacao TIMESTAMP WITH TIME ZONE DEFAULT NOW()
    
);


CREATE TABLE CLIENTE (
    id_cliente SERIAL PRIMARY KEY, 
    cpf VARCHAR(11) UNIQUE NOT NULL, 
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL
);


CREATE TABLE CONTRATO_ALUGUEL (
    id_contrato SERIAL PRIMARY KEY,
    id_cliente INT NOT NULL,
    id_imovel INT NOT NULL,
    valor NUMERIC(15, 2) NOT NULL,
    data_inicio TIMESTAMP NOT NULL, 
    data_fim TIMESTAMP not null,
    ativo BOOLEAN not null, -- controlar se o contrato esta ou não em vigência, comparando a data atual com a data de fim do contrato

    CONSTRAINT fk_cliente FOREIGN KEY (id_cliente) REFERENCES cliente (id_cliente), 
    CONSTRAINT fk_imovel FOREIGN KEY (id_imovel) references imovel (id_imovel)
);

```

Inserção de registros.
```SQL

-- inserção de registros básicos

insert into IMOVEL (tipo, descricao, regiao, endereco, area_m2) 
values ('apartamento', 'grande e aconchegante', 'Bom Retiro','rua marcilio, 89', 15.02)

insert into CLIENTE (cpf, nome, email) 
values ('11000000001', 'Denis Medina', 'denis@medina.com.br');

insert into CONTRATO_ALUGUEL (id_cliente, id_imovel, valor, data_inicio, data_fim) 
values (1, 1 ,2000.00, '2025-08-24', '2026-08-24')


-- verificando
select * from IMOVEL 
select * from CLIENTE
select * from CONTRATO_ALUGUEL 
```
