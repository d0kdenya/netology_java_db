-- Создание таблицы PERSONS
CREATE TABLE PERSONS (
    name           VARCHAR(255) NOT NULL,
    surname        VARCHAR(255) NOT NULL,
    age            INTEGER      NOT NULL,
    phone_number   VARCHAR(50),
    city_of_living VARCHAR(255),
    PRIMARY KEY (name, surname, age)
);
