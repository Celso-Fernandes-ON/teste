CREATE TABLE vehicle(
    id bigserial primary key,
    license_plate varchar(9) not null unique,
    type varchar(10) not null,
    make varchar(20) not null,
    model varchar(30) not null
)