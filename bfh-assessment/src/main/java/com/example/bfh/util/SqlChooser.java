package com.example.bfh.util;

public class SqlChooser {

  public static boolean isEven(String regNo) {
    String digits = regNo.replaceAll("\\D+", "");
    if (digits.length() < 2) throw new IllegalArgumentException("regNo must end with at least two digits");
    int lastTwo = Integer.parseInt(digits.substring(digits.length() - 2));
    return lastTwo % 2 == 0;
  }

  public static String pick(String regNo, String configuredFinalSql) {
    if (configuredFinalSql != null && !configuredFinalSql.isBlank()) {
      return configuredFinalSql.trim();
    }
    boolean even = isEven(regNo);
    if (even) {
      return "/* TODO: paste FINAL SQL for Question 2 here */";
    } else {
      return "/* TODO: paste FINAL SQL for Question 1 here */";
    }
  }
}
