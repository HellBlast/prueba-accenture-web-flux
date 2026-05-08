CREATE TABLE IF NOT EXISTS franquicia(
    id INT AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    PRIMARY KEY (id)
);

CREATE TABLE IF NOT EXISTS sucursal(
    id INT AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    franquicia_id INT,
    PRIMARY KEY (id),
    CONSTRAINT fk_sucursal_franquicia
    FOREIGN KEY (franquicia_id) REFERENCES franquicia(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS producto(
    id INT AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL UNIQUE,
    stock INT,
    sucursal_id INT,
    PRIMARY KEY (id),
    CONSTRAINT fk_product_sucursal
    FOREIGN KEY (sucursal_id) REFERENCES sucursal(id) ON DELETE CASCADE
);