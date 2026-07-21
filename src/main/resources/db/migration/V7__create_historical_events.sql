create table historical_events (
    id bigserial primary key,
    world_id bigint not null references worlds (id),
    character_id bigint references characters (id),
    city_id bigint references cities (id),
    family_id bigint references families (id),
    type varchar(50) not null,
    title varchar(160) not null,
    description varchar(1000) not null,
    event_year integer not null,
    importance integer not null,
    visibility varchar(30) not null,
    source varchar(80) not null,
    created_at timestamp not null default current_timestamp
);

create index idx_historical_events_world_id on historical_events (world_id);
create index idx_historical_events_character_id on historical_events (character_id);
create index idx_historical_events_city_id on historical_events (city_id);
create index idx_historical_events_family_id on historical_events (family_id);
create index idx_historical_events_type on historical_events (type);
create index idx_historical_events_event_year on historical_events (event_year);
