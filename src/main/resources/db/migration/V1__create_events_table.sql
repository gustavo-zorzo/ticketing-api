CREATE TABLE events
(
    id UUID NOT NULL DEFAULT            gen_random_uuid(),
    name        VARCHAR(255)                NOT NULL,
    description VARCHAR(255),
    venue       VARCHAR(255)                NOT NULL,
    city        VARCHAR(255)                NOT NULL,
    starts_at   TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    CONSTRAINT pk_events PRIMARY KEY (id)
);