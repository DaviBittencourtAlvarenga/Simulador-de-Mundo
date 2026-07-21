create table characters (
    id bigserial primary key,
    world_id bigint not null references worlds (id),
    city_id bigint not null references cities (id),
    profession_id bigint references professions (id),
    first_name varchar(80) not null,
    last_name varchar(80) not null,
    sex varchar(20) not null,
    species varchar(40) not null,
    birth_year integer not null,
    death_year integer,
    life_status varchar(30) not null,
    wealth integer not null,
    health integer not null,
    fertility integer not null,
    courage integer not null,
    ambition integer not null,
    empathy integer not null,
    aggressiveness integer not null,
    loyalty integer not null,
    greed integer not null,
    sociability integer not null,
    religiosity integer not null,
    intelligence integer not null,
    discipline integer not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create index idx_characters_world_id on characters (world_id);
create index idx_characters_city_id on characters (city_id);
create index idx_characters_profession_id on characters (profession_id);
create index idx_characters_life_status on characters (life_status);
