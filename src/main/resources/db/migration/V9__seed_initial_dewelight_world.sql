with inserted_world as (
    insert into worlds (name, current_year, current_date, random_seed, status)
    values ('Dewelight', 1, date '0001-01-01', 20260722, 'ACTIVE')
    returning id
),
inserted_continent as (
    insert into continents (world_id, name, discovery_status, center_latitude, center_longitude, map_scale)
    select id, 'Dewelight', 'DISCOVERED', -8.0, 20.0, 1.0
    from inserted_world
    returning id, world_id
),
inserted_regions as (
    insert into regions (
        world_id,
        continent_id,
        name,
        terrain_type,
        discovery_status,
        center_latitude,
        center_longitude,
        danger_level
    )
    select world_id, id, 'Costa de Dewelight', 'COAST', 'DISCOVERED', -5.0, 8.0, 18
    from inserted_continent
    union all
    select world_id, id, 'Terras Centrais', 'PLAINS', 'DISCOVERED', -12.0, 18.0, 12
    from inserted_continent
    union all
    select world_id, id, 'Bosque Sombrio', 'FOREST', 'DISCOVERED', -20.0, 36.0, 45
    from inserted_continent
    union all
    select world_id, id, 'Norte Fragmentado', 'ISLANDS', 'DISCOVERED', 14.0, 24.0, 28
    from inserted_continent
    union all
    select world_id, id, 'Ilhas de Parla', 'ISLANDS', 'DISCOVERED', 22.0, 45.0, 22
    from inserted_continent
    returning id, world_id, name
),
inserted_cities as (
    insert into cities (
        world_id,
        region_id,
        name,
        region,
        founding_year,
        population,
        wealth,
        security,
        available_food,
        population_capacity,
        status
    )
    select world_id, id, 'Cidade de Dewelight', name, 1, 820, 72, 68, 950, 1500, 'ACTIVE'
    from inserted_regions
    where name = 'Costa de Dewelight'
    union all
    select world_id, id, 'Landar', name, 1, 420, 48, 56, 610, 900, 'ACTIVE'
    from inserted_regions
    where name = 'Terras Centrais'
    union all
    select world_id, id, 'Sabeck', name, 1, 260, 38, 42, 330, 600, 'ACTIVE'
    from inserted_regions
    where name = 'Costa de Dewelight'
    union all
    select world_id, id, 'Fandaux', name, 1, 310, 44, 50, 420, 700, 'ACTIVE'
    from inserted_regions
    where name = 'Bosque Sombrio'
    union all
    select world_id, id, 'Parla', name, 1, 190, 52, 61, 240, 450, 'ACTIVE'
    from inserted_regions
    where name = 'Ilhas de Parla'
    returning id, world_id, name
),
inserted_characters as (
    insert into characters (
        world_id,
        city_id,
        profession_id,
        first_name,
        last_name,
        sex,
        species,
        birth_year,
        life_status,
        wealth,
        health,
        fertility,
        courage,
        ambition,
        empathy,
        aggressiveness,
        loyalty,
        greed,
        sociability,
        religiosity,
        intelligence,
        discipline
    )
    select c.world_id, c.id, p.id, 'Arian', 'Dewel', 'MALE', 'HUMAN', -39, 'ALIVE',
           78, 82, 48, 72, 76, 58, 34, 69, 38, 66, 42, 73, 71
    from inserted_cities c
    join professions p on p.name = 'Governante'
    where c.name = 'Cidade de Dewelight'
    union all
    select c.world_id, c.id, p.id, 'Maelis', 'Dewel', 'FEMALE', 'HUMAN', -36, 'ALIVE',
           66, 79, 54, 51, 67, 82, 24, 76, 29, 74, 58, 81, 69
    from inserted_cities c
    join professions p on p.name = 'Sacerdote'
    where c.name = 'Cidade de Dewelight'
    union all
    select c.world_id, c.id, p.id, 'Torvan', 'Landar', 'MALE', 'HUMAN', -31, 'ALIVE',
           41, 86, 61, 69, 54, 47, 42, 63, 31, 52, 28, 49, 75
    from inserted_cities c
    join professions p on p.name = 'Agricultor'
    where c.name = 'Landar'
    union all
    select c.world_id, c.id, p.id, 'Serena', 'Landar', 'FEMALE', 'HUMAN', -29, 'ALIVE',
           39, 84, 65, 45, 49, 76, 20, 70, 24, 68, 35, 57, 72
    from inserted_cities c
    join professions p on p.name = 'Curandeiro'
    where c.name = 'Landar'
    union all
    select c.world_id, c.id, p.id, 'Bren', 'Sabeck', 'MALE', 'HUMAN', -34, 'ALIVE',
           46, 77, 50, 78, 59, 40, 48, 55, 36, 44, 22, 53, 68
    from inserted_cities c
    join professions p on p.name = 'Soldado'
    where c.name = 'Sabeck'
    union all
    select c.world_id, c.id, p.id, 'Elira', 'Fandaux', 'FEMALE', 'HUMAN', -27, 'ALIVE',
           33, 81, 67, 62, 46, 61, 31, 67, 26, 58, 40, 64, 70
    from inserted_cities c
    join professions p on p.name = 'Cacador'
    where c.name = 'Fandaux'
    union all
    select c.world_id, c.id, p.id, 'Pavel', 'Parla', 'MALE', 'HUMAN', -42, 'ALIVE',
           58, 74, 43, 55, 71, 49, 30, 60, 47, 72, 33, 69, 64
    from inserted_cities c
    join professions p on p.name = 'Comerciante'
    where c.name = 'Parla'
    union all
    select c.world_id, c.id, p.id, 'Naria', 'Parla', 'FEMALE', 'HUMAN', -38, 'ALIVE',
           54, 76, 49, 48, 63, 71, 22, 65, 39, 75, 37, 72, 66
    from inserted_cities c
    join professions p on p.name = 'Comerciante'
    where c.name = 'Parla'
    returning id, world_id, city_id, first_name, last_name
),
inserted_families as (
    insert into families (
        world_id,
        founder_id,
        origin_city_id,
        current_city_id,
        name,
        wealth,
        reputation,
        status
    )
    select world_id, id, city_id, city_id, last_name, 72, 64, 'ACTIVE'
    from inserted_characters
    where first_name = 'Arian' and last_name = 'Dewel'
    union all
    select world_id, id, city_id, city_id, last_name, 42, 46, 'ACTIVE'
    from inserted_characters
    where first_name = 'Torvan' and last_name = 'Landar'
    union all
    select world_id, id, city_id, city_id, last_name, 38, 41, 'ACTIVE'
    from inserted_characters
    where first_name = 'Bren' and last_name = 'Sabeck'
    union all
    select world_id, id, city_id, city_id, last_name, 34, 48, 'ACTIVE'
    from inserted_characters
    where first_name = 'Elira' and last_name = 'Fandaux'
    union all
    select world_id, id, city_id, city_id, last_name, 56, 52, 'ACTIVE'
    from inserted_characters
    where first_name = 'Pavel' and last_name = 'Parla'
    returning id, world_id, name
)
insert into historical_events (
    world_id,
    type,
    title,
    description,
    event_year,
    importance,
    visibility,
    source
)
select id,
       'WORLD_CREATED',
       'Primeiro registro de Dewelight',
       'Os primeiros registros conhecidos de Dewelight foram organizados para iniciar a simulacao do mundo vivo.',
       1,
       80,
       'PUBLIC',
       'SeedInitialDewelight'
from inserted_world
union all
select world_id,
       'CONTINENT_DISCOVERED',
       'Continente de Dewelight mapeado',
       'O continente inicial de Dewelight foi marcado como a primeira grande massa de terra conhecida.',
       1,
       70,
       'PUBLIC',
       'SeedInitialDewelight'
from inserted_continent
union all
select world_id,
       'REGION_DISCOVERED',
       'Primeiras regioes catalogadas',
       'Costa de Dewelight, Terras Centrais, Bosque Sombrio, Norte Fragmentado e Ilhas de Parla foram registradas no mapa.',
       1,
       60,
       'PUBLIC',
       'SeedInitialDewelight'
from inserted_continent;

update characters c
set family_id = f.id
from families f
join worlds w on w.id = f.world_id
where c.world_id = f.world_id
  and c.last_name = f.name
  and w.name = 'Dewelight';

update characters c
set spouse_id = spouse.id
from characters spouse
join worlds w on spouse.world_id = w.id
where c.world_id = w.id
  and w.name = 'Dewelight'
  and (
    (c.first_name = 'Arian' and c.last_name = 'Dewel' and spouse.first_name = 'Maelis' and spouse.last_name = 'Dewel')
    or (c.first_name = 'Maelis' and c.last_name = 'Dewel' and spouse.first_name = 'Arian' and spouse.last_name = 'Dewel')
    or (c.first_name = 'Torvan' and c.last_name = 'Landar' and spouse.first_name = 'Serena' and spouse.last_name = 'Landar')
    or (c.first_name = 'Serena' and c.last_name = 'Landar' and spouse.first_name = 'Torvan' and spouse.last_name = 'Landar')
    or (c.first_name = 'Pavel' and c.last_name = 'Parla' and spouse.first_name = 'Naria' and spouse.last_name = 'Parla')
    or (c.first_name = 'Naria' and c.last_name = 'Parla' and spouse.first_name = 'Pavel' and spouse.last_name = 'Parla')
  );
