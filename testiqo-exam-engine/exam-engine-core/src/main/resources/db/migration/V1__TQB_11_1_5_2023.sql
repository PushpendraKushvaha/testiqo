--table creation
CREATE
    TABLE
        DOMAIN(
            id serial NOT NULL,
            name VARCHAR(255) NOT NULL,
            uid VARCHAR(255) NOT NULL,
            PRIMARY KEY(id)
        );

CREATE
    TABLE
        topic(
            id serial NOT NULL,
            name VARCHAR(255) NOT NULL,
            uid VARCHAR(255) NOT NULL,
            domain_id INTEGER NOT NULL,
            PRIMARY KEY(id),
            CONSTRAINT FK_topic_domain FOREIGN KEY(domain_id) REFERENCES DOMAIN(id)
        );

CREATE
    TABLE
        question(
            id serial NOT NULL,
            created_by VARCHAR(255),
            created_date TIMESTAMP(6) NOT NULL,
            updated_by VARCHAR(255),
            updated_date TIMESTAMP(6),
            is_archive BOOLEAN DEFAULT FALSE,
            complexity VARCHAR(255),
            is_deleted BOOLEAN DEFAULT FALSE,
            marks INTEGER NOT NULL,
            question VARCHAR(255) NOT NULL,
            is_theoretical BOOLEAN DEFAULT FALSE,
            TYPE VARCHAR(255) NOT NULL,
            uid VARCHAR(255) NOT NULL,
            domain_id INTEGER NOT NULL,
            topic_id INTEGER NOT NULL,
            PRIMARY KEY(id),
            CONSTRAINT FK_question_domain FOREIGN KEY(domain_id) REFERENCES DOMAIN(id),
            CONSTRAINT FK_question_topic FOREIGN KEY(topic_id) REFERENCES topic(id)
        );

CREATE
    TABLE
        question_mcq(
            id serial NOT NULL,
            is_answer BOOLEAN DEFAULT FALSE,
            OPTION VARCHAR(255) NOT NULL,
            uid VARCHAR(255) NOT NULL,
            question_id INTEGER,
            PRIMARY KEY(id),
            CONSTRAINT FK_mcq_question FOREIGN KEY(question_id) REFERENCES question(id)
        );