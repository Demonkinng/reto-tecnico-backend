CREATE TABLE person
(
    id             UUID         NOT NULL,
    name           VARCHAR(100) NOT NULL,
    gender         VARCHAR(6)   NOT NULL,
    age            INTEGER      NOT NULL,
    identification VARCHAR(10)  NOT NULL,
    address        VARCHAR(200) NOT NULL,
    phone_number   VARCHAR(10)  NOT NULL,
    version        BIGINT       NOT NULL DEFAULT 0,

    CONSTRAINT pk_person PRIMARY KEY (id),
    CONSTRAINT ck_person_gender CHECK (gender IN ('MALE', 'FEMALE')),
    CONSTRAINT uk_person_identification UNIQUE (identification),
    CONSTRAINT ck_person_age CHECK (age >= 0),
    CONSTRAINT ck_person_version CHECK (version >= 0)
);

CREATE TABLE customer
(
    customer_id   UUID         NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    active        BOOLEAN      NOT NULL DEFAULT TRUE,

    CONSTRAINT pk_customer PRIMARY KEY (customer_id),
    CONSTRAINT fk_customer_person FOREIGN KEY (customer_id) REFERENCES person (id)
);