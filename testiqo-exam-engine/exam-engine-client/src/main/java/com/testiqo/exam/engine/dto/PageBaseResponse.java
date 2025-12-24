package com.testiqo.exam.engine.dto;

public record PageBaseResponse<T>(
    Integer resultCode,
    String resultMessage,
    Long totalItems,
    Integer totalPages,
    Integer currentPage,
    T data) {

  public PageBaseResponse(Integer resultCode, String resultMessage) {
    this(resultCode, resultMessage, null, null, null, null);
  }

  public PageBaseResponse(
      Integer resultCode,
      String resultMessage,
      Long totalItems,
      Integer totalPages,
      Integer currentPage,
      T data) {
    this.resultCode = resultCode;
    this.resultMessage = resultMessage;
    this.totalItems = totalItems;
    this.data = data;
    this.totalPages = totalPages;
    this.currentPage = currentPage;
  }
}
