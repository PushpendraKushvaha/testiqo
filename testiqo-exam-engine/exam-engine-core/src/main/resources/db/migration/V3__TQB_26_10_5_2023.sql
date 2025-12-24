CREATE
    TABLE
        exam_question(
            id serial NOT NULL,
            created_by VARCHAR(255),
            created_date TIMESTAMP(6) NULL,
            updated_by VARCHAR(255),
            updated_date TIMESTAMP(6),
            is_deleted BOOLEAN DEFAULT FALSE,
            uid VARCHAR(255) NOT NULL,
            exam_id INTEGER NOT NULL,
            question_id INTEGER NOT NULL,
            PRIMARY KEY(id),
            CONSTRAINT FK_exam_question_exam FOREIGN KEY(exam_id) REFERENCES exam(id),
            CONSTRAINT FK_exam_question_question FOREIGN KEY(question_id) REFERENCES question(id)
        );