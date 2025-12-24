--table creation
CREATE
    TABLE
        exam_result(
            id serial NOT NULL,
            uid VARCHAR(255) NOT NULL,
            candidate VARCHAR(255) NOT NULL,
            email VARCHAR(255) NOT NULL,
            marks FLOAT(53) DEFAULT 0,
            is_pass BOOLEAN DEFAULT FALSE,
            is_agree BOOLEAN DEFAULT FALSE,
            start_time TIMESTAMP(6) NULL,
            end_time TIMESTAMP(6),
            exam_id INTEGER NOT NULL,
            exam_result_question_id INTEGER NULL,
            PRIMARY KEY(id),
            CONSTRAINT FK_exam_result_exam FOREIGN KEY(exam_id) REFERENCES exam(id)
            CONSTRAINT FK_exam_exam_result_question_id FOREIGN KEY(exam_result_question_id) REFERENCES exam_result_question(id)
        );