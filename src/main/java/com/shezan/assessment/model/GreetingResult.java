package com.shezan.assessment.model;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * GreetingResult class that contains the result of a greeting method.
 */
@Getter
@AllArgsConstructor(access = AccessLevel.PRIVATE)
public class GreetingResult {

  private final boolean success;
  private final String message;

  /**
   * Creates a successful greeting result.
   *
   * @param greeting the greeting message
   * @return a successful GreetingResult
   */
  public static GreetingResult success(String greeting) {
    return new GreetingResult(true, greeting);
  }

  /**
   * Creates a failed greeting result.
   *
   * @param errorMessage the error message
   * @return a failed GreetingResult
   */
  public static GreetingResult failure(String errorMessage) {
    return new GreetingResult(false, errorMessage);
  }
}
