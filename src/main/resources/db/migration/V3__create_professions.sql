create table professions (
    id bigserial primary key,
    name varchar(80) not null unique,
    category varchar(60) not null,
    average_income integer not null,
    minimum_age integer not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create index idx_professions_category on professions (category);

insert into professions (name, category, average_income, minimum_age) values
    ('Trabalhador comum', 'GERAL', 8, 14),
    ('Agricultor', 'PRODUCAO', 10, 14),
    ('Ferreiro', 'ARTESANATO', 18, 16),
    ('Comerciante', 'COMERCIO', 20, 16),
    ('Soldado', 'MILITAR', 15, 16),
    ('Sacerdote', 'RELIGIAO', 16, 18),
    ('Curandeiro', 'SAUDE', 18, 18),
    ('Cacador', 'PRODUCAO', 12, 15),
    ('Construtor', 'ARTESANATO', 14, 16),
    ('Governante', 'POLITICA', 50, 25);
