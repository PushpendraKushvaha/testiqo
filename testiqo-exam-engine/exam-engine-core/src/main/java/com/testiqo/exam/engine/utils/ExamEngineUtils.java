package com.testiqo.exam.engine.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

public class ExamEngineUtils {

  public static String generateExamCode(String domainName) {
    StringBuilder codeBuilder = new StringBuilder();
    LocalDateTime currentDate = LocalDateTime.now();
    DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(Constant.DATE_FORMAT);
    String formattedDate = dateFormatter.format(currentDate);
    String randomChars = getRandomCharString(3);
    String domain = domainName.substring(0, 2).toUpperCase();
    codeBuilder.append(Constant.PROJECT_CODE);
    codeBuilder.append(domain);
    codeBuilder.append(randomChars);
    codeBuilder.append(formattedDate);
    return codeBuilder.toString();
  }

  private static String getRandomCharString(int charString) {
    Random random = new Random();
    StringBuilder sb = new StringBuilder();
    for (int i = 0; i < charString; i++) {
      char c = (char) (random.nextInt(26) + 'a');
      sb.append(c);
    }
    return sb.toString().toUpperCase();
  }
}
