create table worlds (
    id bigserial primary key,
    name varchar(120) not null,
    current_year integer not null,
    current_date date not null,
    random_seed bigint not null,
    status varchar(30) not null,
    created_at timestamp not null default current_timestamp,
    updated_at timestamp not null default current_timestamp
);

create index idx_worlds_status on worlds (status);
