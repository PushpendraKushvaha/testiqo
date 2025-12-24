package com.testiqo.exam.engine.utils;

import com.testiqo.exam.engine.dto.BaseResponse;

public class BaseResponseUtil {
  public static BaseResponse createBaseResponseForDelete() {
    return new BaseResponse<>(1001, "Successfully Deleted");
  }
}
