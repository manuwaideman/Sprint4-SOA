CREATE TABLE perfis_investidor (
                                 id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                 usuario_id BIGINT NOT NULL,
                                 nivel_de_risco VARCHAR(255) NOT NULL
);
