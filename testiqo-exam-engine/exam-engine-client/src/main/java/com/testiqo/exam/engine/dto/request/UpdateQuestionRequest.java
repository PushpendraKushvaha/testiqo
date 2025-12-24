package com.testiqo.exam.engine.dto.request;

import com.testiqo.exam.engine.dto.Topic;
import com.testiqo.exam.engine.enums.QuestionTypeEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record UpdateQuestionRequest(
    @NotNull(message = "{uid.not.null.empty.blank}")
        @NotEmpty(message = "{uid.not.null.empty.blank}")
        @NotBlank(message = "{uid.not.null.empty.blank}")
        String uid,
    @NotNull(message = "{question.not.null.empty.blank}")
        @NotEmpty(message = "{question.not.null.empty.blank}")
        @NotBlank(message = "{question.not.null.empty.blank}")
        String question,
    @NotNull(message = "{question.type.not.null.empty.blank}") QuestionTypeEnum type,
    @NotNull(message = "{topic.not.null.empty.blank}") Topic topic,
    List<QuestionMcqRequest> questionMcq) {}
