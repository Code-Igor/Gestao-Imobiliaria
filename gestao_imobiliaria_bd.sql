-- antes de tudo, ignore o fato dos comandos estarem tanto em minuscula e maiuscula, meu dbeaver estava autocorrigindo e não consegui arrumar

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

ALTER TABLE IMOVEL
ADD COLUMN disponivel_aluguel BOOLEAN DEFAULT TRUE;

-- automatizando a disponibilidade
CREATE OR REPLACE FUNCTION atualizar_disponibilidade_imovel()
RETURNS TRIGGER AS $$
BEGIN
    -- se um contrato foi INSERIDO ou ATUALIZADO
    IF (TG_OP = 'INSERT' OR TG_OP = 'UPDATE') THEN
        -- marca o imóvel como INDISPONÍVEL
        UPDATE IMOVEL
        SET disponivel_aluguel = FALSE
        WHERE id_imovel = NEW.id_imovel;
        RETURN NEW;
    END IF;

    -- se um contrato foi DELETADO
    IF (TG_OP = 'DELETE') THEN
        --	marca o imóvel como DISPONÍVEL novamente
        UPDATE IMOVEL
        SET disponivel_aluguel = TRUE
        WHERE id_imovel = OLD.id_imovel;
        RETURN OLD;
    END IF;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_atualizar_disponibilidade
AFTER INSERT OR DELETE ON CONTRATO_ALUGUEL
FOR EACH ROW
EXECUTE FUNCTION atualizar_disponibilidade_imovel();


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


-- funcao para dar o valor a coluna ativo automaticamente de acordo com cada atualização na tabela
CREATE OR REPLACE FUNCTION atualizar_contrato_ativo()
RETURNS TRIGGER AS $$
BEGIN
    NEW.ativo = (NEW.data_fim >= CURRENT_DATE);
    RETURN NEW;
END;
$$ LANGUAGE plpgsql;

CREATE TRIGGER trg_atualizar_contrato_ativo
BEFORE INSERT OR UPDATE ON CONTRATO_ALUGUEL
FOR EACH ROW
EXECUTE FUNCTION atualizar_contrato_ativo();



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



-- procedures de cadastro, que irá ser acessada pelo java

CREATE PROCEDURE cadastrar_imovel (
    tipo VARCHAR(100), 
    descricao TEXT,
    regiao VARCHAR(255),
    endereco VARCHAR(255),
    area_m2 NUMERIC(6, 2)
)
LANGUAGE plpgsql
AS $$
BEGIN
	INSERT INTO IMOVEL (tipo, descricao, regiao, endereco, area_m2) 
	VALUES (tipo, descricao, regiao, endereco, area_m2);
END;
$$;


CREATE PROCEDURE cadastrar_cliente (
	cpf VARCHAR(11),
	nome VARCHAR(255),
	email VARCHAR(255)
)
LANGUAGE plpgsql
AS $$
BEGIN
	INSERT INTO CLIENTE (cpf, nome, email) 
    VALUES (cpf, nome, email);
END;
$$;


create or replace procedure cadastrar_contrato_aluguel (
	id_cliente int,
	id_imovel int,
	valor numeric(15, 2),
	data_inicio TIMESTAMP WITHOUT TIME ZONE,
	data_fim TIMESTAMP WITHOUT TIME ZONE
)
LANGUAGE plpgsql
AS $$
BEGIN
	INSERT INTO CONTRATO_ALUGUEL (id_cliente, id_imovel, valor, data_inicio, data_fim) 
    VALUES (id_cliente, id_imovel, valor, data_inicio, data_fim);
END;
$$;