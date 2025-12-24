ALTER TABLE
    exam ADD COLUMN negative_scoring_enabled BOOLEAN DEFAULT FALSE,
    ADD COLUMN deduction_marks float8 DEFAULT NULL;