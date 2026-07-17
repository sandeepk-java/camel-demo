CREATE TABLE IF NOT EXISTS learning_db.users(
username VARCHAR(50) PRIMARY KEY,
password VARCHAR(100) NOT NULL,
enabled BOOLEAN NOT NULL
);

CREATE TABLE IF NOT EXISTS learning_db.authorities (
username VARCHAR(50) NOT NULL,
authority VARCHAR(50) NOT NULL,
CONSTRAINT fk_authorities_users FOREIGN KEY(username) REFERENCES users(username)
);

CREATE UNIQUE INDEX IF NOT EXISTS idx_auth_username ON learning_db.authorities (username, authority);



INSERT INTO learning_db.users (username, password, enabled) VALUES ('user', 'passwordjdbc', true);
INSERT INTO learning_db.users (username, password, enabled) VALUES ('admin', 'adminpassword', true);
INSERT INTO learning_db.authorities (username, authority) VALUES ('user', 'ROLE_USER');
INSERT INTO learning_db.authorities (username, authority) VALUES ('admin', 'ROLE_USER');
INSERT INTO learning_db.authorities (username, authority) VALUES ('admin', 'ROLE_ADMIN');

update users set password='$2a$10$dTs.L4vA2pdp8xYVBxSZleMucoxg.lRJv/erL4JDREDdm/ot728s6' where username='user';