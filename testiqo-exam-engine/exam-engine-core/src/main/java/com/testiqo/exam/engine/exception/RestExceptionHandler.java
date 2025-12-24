package com.testiqo.exam.engine.exception;

import com.testiqo.exam.engine.dto.BaseResponse;
import com.testiqo.exam.engine.enums.ResultCode;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.ConstraintViolationException;
import java.util.List;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {
  @ExceptionHandler(value = TestiqoException.class)
  public BaseResponse<Object> customExceptionHandler(TestiqoException exception) {
    return new BaseResponse<>(exception.getErrorCode(), exception.getErrorMessage());
  }

  @ExceptionHandler(value = MethodArgumentNotValidException.class)
  public BaseResponse<Object> methodArgumentNotValidExceptionHandler(
      MethodArgumentNotValidException exception) {
    List<String> errorMessages =
        exception.getBindingResult().getAllErrors().stream()
            .map(DefaultMessageSourceResolvable::getDefaultMessage)
            .toList();
    return new BaseResponse<>(
        ResultCode.BAD_REQUEST.getValue(), ResultCode.BAD_REQUEST.getName(), errorMessages);
  }

  @ExceptionHandler(value = ConstraintViolationException.class)
  public BaseResponse<Object> constrainViolationExceptionHandler(
      ConstraintViolationException exception) {
    List<String> errorMessages =
        exception.getConstraintViolations().stream().map(ConstraintViolation::getMessage).toList();
    return new BaseResponse<>(
        ResultCode.CONSTRAINT_VIOLATION.getValue(),
        ResultCode.CONSTRAINT_VIOLATION.getName(),
        errorMessages);
  }

  @ExceptionHandler(value = IllegalArgumentException.class)
  public BaseResponse<Object> illegalArgumentExceptionHandler(IllegalArgumentException exception) {
    return new BaseResponse<>(
        ResultCode.BAD_REQUEST.getValue(),
        ResultCode.BAD_REQUEST.getName(),
        exception.getMessage());
  }

  @ExceptionHandler(Exception.class)
  public BaseResponse<Object> handleException(Exception exception) {
    return new BaseResponse<>(ResultCode.SOMETHING_WENT_WRONG.getValue(), exception.getMessage());
  }
}
