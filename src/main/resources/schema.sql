CREATE table member(
    id INTEGER AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(128) NOT null,
    email varchar(256) not null,
    password varchar(256)
);