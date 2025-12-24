package com.testiqo.exam.engine.utils.questionMcq;

import com.testiqo.exam.engine.dto.request.QuestionMcqRequest;
import com.testiqo.exam.engine.dto.response.GetQuestionMcqResponse;
import com.testiqo.exam.engine.dto.response.QuestionMcqResponse;
import com.testiqo.exam.engine.entity.QuestionMcq;
import java.util.ArrayList;
import java.util.List;

public class QuestionMcqTestData {
  public static final List<QuestionMcq> questionMcq = createMcq();

  public static List<QuestionMcq> createMcq() {
    List<QuestionMcq> questionMcq = new ArrayList<>();
    questionMcq.add(new QuestionMcq("6594c5d5-9c32-45eb-9664-d4bd7f085fa7", "Test1", true));
    questionMcq.add(new QuestionMcq("8694c5d5-9c32-55eb-9664-d5bd7f085fa8", "Test2", false));
    questionMcq.add(new QuestionMcq("9794c5d5-9c32-65eb-9664-d6bd7f085fa9", "Test3", false));
    questionMcq.add(new QuestionMcq("5894c5d5-9c32-75eb-9664-d7bd7f085fa7", "Test4", false));
    return questionMcq;
  }

  public static List<QuestionMcqRequest> createQuestionMcqRequest() {
    return List.of(
        new QuestionMcqRequest("Test1", false),
        new QuestionMcqRequest("Test2", false),
        new QuestionMcqRequest("Test3", false),
        new QuestionMcqRequest("Test4", true));
  }

  public static List<QuestionMcqResponse> createQuestionMcqResponse() {
    return List.of(
        new QuestionMcqResponse("Test1", true),
        new QuestionMcqResponse("Test2", false),
        new QuestionMcqResponse("Test3", false),
        new QuestionMcqResponse("Test4", false));
  }

  public static List<GetQuestionMcqResponse> questionMcqResponseList() {
    return List.of(
        new GetQuestionMcqResponse("Exception", "3d98db1d-b240-4499-8c7b-03fd7f682e33"),
        new GetQuestionMcqResponse("Abstraction", "a146a7aa-5ce9-45cc-906f-ed176f56ab60"),
        new GetQuestionMcqResponse("Encapsulation", "ba5d147f-1986-486c-ad79-2d8b9d108340"),
        new GetQuestionMcqResponse("Polymorphism", "c473145c-7827-4b32-989d-ab0a20e76479"));
  }
}
