CREATE TABLE usuarios (
        id SERIAL PRIMARY KEY,
        nome VARCHAR(100) ,
        login VARCHAR(100) NOT NULL  UNIQUE,
        senha VARCHAR(100) NOT NULL
    );
