CREATE
    TABLE
        exam(
            id serial NOT NULL,
            created_by VARCHAR(255) NULL,
            created_date TIMESTAMP(6) NOT NULL,
            updated_by VARCHAR(255) NULL,
            updated_date TIMESTAMP(6) NULL,
            is_archive bool NULL DEFAULT FALSE,
            is_deleted bool NULL DEFAULT FALSE,
            description VARCHAR(255) NULL,
            duration int4 NOT NULL,
            exam_code VARCHAR(255) NOT NULL,
            name VARCHAR(255) NOT NULL,
            pass_marks float8 NOT NULL,
            total_marks int4 NOT NULL,
            uid VARCHAR(255) NOT NULL,
            domain_id INTEGER NOT NULL,
            PRIMARY KEY(id),
            CONSTRAINT FK_exam_domain FOREIGN KEY(domain_id) REFERENCES DOMAIN(id)
        );