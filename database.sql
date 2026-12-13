CREATE
DATABASE IF NOT EXISTS practice_db;

USE
practice_db;

CREATE TABLE IF NOT EXISTS students
(
    id
    INT
    PRIMARY
    KEY,
    name
    VARCHAR
(
    100
),
    age INT,
    course VARCHAR
(
    50
)
    );