CREATE TABLE users
(
    id       BIGINT AUTO_INCREMENT NOT NULL,
    username VARCHAR(255)          NULL,
    password VARCHAR(255)          NULL,
    CONSTRAINT pk_users PRIMARY KEY (id)
);

CREATE TABLE user_roles
(
    user_id BIGINT NOT NULL,
    roles VARCHAR(255) NOT NULL,
    PRIMARY KEY (user_id, roles)
);

ALTER TABLE user_roles
    ADD CONSTRAINT FK_USER_ROLES_ON_USER
    FOREIGN KEY (user_id) REFERENCES users(id);
	
CREATE TABLE restaurants
(
    id BIGINT NOT NULL,
    CONSTRAINT pk_restaurants PRIMARY KEY (id)
);

ALTER TABLE restaurants
    ADD CONSTRAINT FK_RESTAURANTS_ON_ID FOREIGN KEY (id) REFERENCES users (id);
	
CREATE TABLE menus
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    name          VARCHAR(255)          NULL,
    price         INT                   NOT NULL,
    `description` VARCHAR(255)          NULL,
    restaurant_id BIGINT                NOT NULL,
    CONSTRAINT pk_menus PRIMARY KEY (id)
);

ALTER TABLE menus
    ADD CONSTRAINT FK_MENUS_ON_RESTAURANT FOREIGN KEY (restaurant_id) REFERENCES restaurants (id);
	
CREATE TABLE orders
(
    id            BIGINT AUTO_INCREMENT NOT NULL,
    status        VARCHAR(255)          NOT NULL,
    restaurant_id BIGINT                NOT NULL,
    CONSTRAINT pk_orders PRIMARY KEY (id)
);

ALTER TABLE orders
    ADD CONSTRAINT FK_ORDERS_ON_RESTAURANT FOREIGN KEY (restaurant_id) REFERENCES restaurants (id);
	
