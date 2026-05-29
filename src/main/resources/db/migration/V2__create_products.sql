CREATE TABLE products (
                          id          BIGSERIAL PRIMARY KEY,
                          name        VARCHAR(200)   NOT NULL,
                          description TEXT,
                          price       DECIMAL(10, 2) NOT NULL,
                          stock       INTEGER        NOT NULL,
                          slug        VARCHAR(255)   UNIQUE,
                          deleted     BOOLEAN        NOT NULL DEFAULT FALSE,
                          category_id BIGINT,
                          created_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          updated_at  TIMESTAMP      NOT NULL DEFAULT CURRENT_TIMESTAMP,
                          CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories(id)
);
ALTER TABLE products ADD COLUMN category VARCHAR(255);
ALTER TABLE products ALTER COLUMN price TYPE double precision;