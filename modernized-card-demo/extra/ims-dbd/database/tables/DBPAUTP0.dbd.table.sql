CREATE TABLE DBPAUTP0_PAUTSUM0(
    _id BIGSERIAL PRIMARY KEY,
    _parent bigint,
    _concatkey bytea,
    ACCNTID bytea not null,
    _UNNAMED_1 bytea);

CREATE TABLE DBPAUTP0_PAUTDTL1(
    _id BIGSERIAL PRIMARY KEY,
    _parent bigint,
    _concatkey bytea,
    PAUT9CTS bytea not null,
    _UNNAMED_1 bytea);

