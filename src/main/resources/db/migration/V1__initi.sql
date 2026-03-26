CREATE TABLE md_user (
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         email VARCHAR(255) NOT NULL,
                         password VARCHAR(255) NOT NULL
);

CREATE TABLE md_habit (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          name VARCHAR(255),
                          description VARCHAR(255),
                          user_id BIGINT,
                          CONSTRAINT fk_md_user FOREIGN KEY (user_id) REFERENCES md_user(id)
);

CREATE TABLE md_habit_record (
                                 id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                 date_record DATE,
                                 done BOOLEAN,
                                 habit_id BIGINT,
                                 CONSTRAINT fk_md_habit FOREIGN KEY (habit_id) REFERENCES md_habit(id)
);