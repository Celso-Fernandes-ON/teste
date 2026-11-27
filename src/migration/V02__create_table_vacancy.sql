CREATE TABLE vacancy(
    id bigserial primary key,
    active boolean not null default true,
    name varchar(10) not null unique,
    type varchar(10) not null,
    status varchar(10) not null
)