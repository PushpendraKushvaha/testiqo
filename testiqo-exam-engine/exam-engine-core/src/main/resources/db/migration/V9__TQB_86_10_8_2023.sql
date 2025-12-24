CREATE
    TABLE
        exam_result_question(
            id serial NOT NULL,
            question_no int4 NOT NULL,
            is_skipped bool NULL DEFAULT FALSE,
            is_review_required bool NULL DEFAULT FALSE,
            uid VARCHAR(255) NOT NULL,
            question_id int4 NULL,
            exam_result_id int4 NOT NULL,
            CONSTRAINT exam_result_question_pkeys PRIMARY KEY(id),
            CONSTRAINT FK_exam_result_id FOREIGN KEY(exam_result_id) REFERENCES exam_result(id),
            CONSTRAINT FK_question_id FOREIGN KEY(question_id) REFERENCES question(id)
        );

--ALTER TABLE
--    exam_result_details DROP
--        COLUMN skipped,
--        DROP
--            COLUMN flag;

