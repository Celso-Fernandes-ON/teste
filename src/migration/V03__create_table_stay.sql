CREATE TABLE stay(
    ticket bigserial primary key,

    observation varchar(200),
    status varchar(20) not null ,

    date_start timestamp not null ,
    date_end timestamp,

    kwh_consumed numeric(10,2),
    cost_parking numeric(10,2),
    cost_charging numeric(10,2),
    amount_paid numeric(10,2),

    id_vehicle bigint not null references vehicle(id),
    id_vacancy bigint not null references vacancy(id)
)