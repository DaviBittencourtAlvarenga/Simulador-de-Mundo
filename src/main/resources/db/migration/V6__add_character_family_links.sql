alter table characters
    add column father_id bigint references characters (id),
    add column mother_id bigint references characters (id),
    add column spouse_id bigint references characters (id);

create index idx_characters_father_id on characters (father_id);
create index idx_characters_mother_id on characters (mother_id);
create index idx_characters_spouse_id on characters (spouse_id);
