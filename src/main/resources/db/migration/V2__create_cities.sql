create table cities (
    id bigserial primary key,
    world_id bigint not null references worlds (id),
    name varchar(120) not null,
    region varchar(120) not null,
    founding_year integer not null,
    population integer not null,
    wealth integer not null,
    security integer not null,
    available_food integer not null,
    population_capacity integer not null,
    status varchar(30) not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create index idx_cities_world_id on cities (world_id);
create index idx_cities_status on cities (status);
