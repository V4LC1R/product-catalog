CREATE SCHEMA IF NOT EXISTS core;

CREATE TABLE core.brands (
   id UUID PRIMARY KEY DEFAULT uuidv7(),
   name VARCHAR(255) NOT NULL,
   active BOOLEAN DEFAULT TRUE
);

CREATE TABLE core.products (
    id UUID PRIMARY KEY DEFAULT uuidv7(),
    brand_id UUID NOT NULL,
    name VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    active BOOLEAN DEFAULT TRUE,

    CONSTRAINT fk_product_brand FOREIGN KEY (brand_id) REFERENCES core.brands (id)
);