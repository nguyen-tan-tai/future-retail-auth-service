TRUNCATE TABLE user_roles CASCADE;
TRUNCATE TABLE users CASCADE;

INSERT INTO users (id, username, password, status) VALUES
(1, 'user1', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(2, 'user2', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(3, 'user3', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(4, 'user4', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(5, 'user5', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(6, 'user6', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(7, 'user7', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'PENDING'),
(8, 'user8', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(9, 'user9', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(10, 'user10', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(11, 'user11', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE'),
(12, 'user12', '$argon2id$v=19$m=16384,t=2,p=1$JBxj4rbHOH2BuUxSe/UGew$abQ/2WyKoz/boAZNR8SSo0b2Fik+zal6YGJgWd6YYSE', 'ACTIVE');

INSERT INTO user_roles (user_id, role_id) VALUES
(1, 5),
(2, 4),
(3, 3),
(4, 3),
(5, 1),
(6, 1),
(7, 1),
(8, 2),
(9, 2),
(10, 1),
(11, 1),
(12, 2);
