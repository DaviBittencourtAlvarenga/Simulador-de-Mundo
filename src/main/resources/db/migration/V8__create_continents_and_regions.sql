create table continents (
    id bigserial primary key,
    world_id bigint not null references worlds (id),
    name varchar(120) not null,
    discovery_status varchar(30) not null,
    center_latitude double precision not null,
    center_longitude double precision not null,
    map_scale double precision not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create index idx_continents_world_id on continents (world_id);
create index idx_continents_discovery_status on continents (discovery_status);

create table regions (
    id bigserial primary key,
    world_id bigint not null references worlds (id),
    continent_id bigint not null references continents (id),
    name varchar(120) not null,
    terrain_type varchar(60) not null,
    discovery_status varchar(30) not null,
    center_latitude double precision not null,
    center_longitude double precision not null,
    danger_level integer not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create index idx_regions_world_id on regions (world_id);
create index idx_regions_continent_id on regions (continent_id);
create index idx_regions_discovery_status on regions (discovery_status);

alter table cities add column region_id bigint references regions (id);

create index idx_cities_region_id on cities (region_id);
