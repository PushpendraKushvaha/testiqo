CREATE
    TABLE
        public.exam_result_details(
            id serial4 NOT NULL,
            answer VARCHAR(255) NULL,
            question_no int4 NOT NULL,
            uid VARCHAR(255) NULL,
            question_id int4 NULL,
            exam_result_id int4 NULL,
            CONSTRAINT exam_result_details_pkey PRIMARY KEY(id),
            CONSTRAINT fknq9if3549uqq73lob7il144en FOREIGN KEY(exam_result_id) REFERENCES public.exam_result(id),
            CONSTRAINT fkse78h9oe0m09gu1yu5t48v27o FOREIGN KEY(question_id) REFERENCES public.question(id)
        );