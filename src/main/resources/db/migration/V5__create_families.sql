create table families (
    id bigserial primary key,
    world_id bigint not null references worlds (id),
    founder_id bigint references characters (id),
    origin_city_id bigint not null references cities (id),
    current_city_id bigint not null references cities (id),
    name varchar(80) not null,
    wealth integer not null,
    reputation integer not null,
    status varchar(30) not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

alter table characters
    add column family_id bigint references families (id);

create index idx_families_world_id on families (world_id);
create index idx_families_current_city_id on families (current_city_id);
create index idx_families_status on families (status);
create index idx_characters_family_id on characters (family_id);
