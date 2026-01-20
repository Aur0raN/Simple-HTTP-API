package com.shezan.assessment.service;

import com.shezan.assessment.model.GreetingResult;
import org.springframework.stereotype.Service;

@Service
public class GreetingService {

  private static final String INVALID_INPUT_ERROR = "Invalid Input";
  private static final String HELLO_MESSAGE_PREFIX = "Hello ";

  /**
   * Processes a greeting request by validating the name and generating an appropriate greeting.
   * This method contains pure business logic without HTTP concerns.
   *
   * @param name the name to be greeted
   * @return GreetingResult containing either a success greeting or an error message
   */
  public GreetingResult processGreeting(String name) {
    if (name == null || name.isEmpty()) {
      return GreetingResult.failure(INVALID_INPUT_ERROR);
    }

    String trimmedName = name.trim();

    if (isFirstHalfOfAlphabet(trimmedName)) {
      return GreetingResult.success(HELLO_MESSAGE_PREFIX + formatName(trimmedName));
    }

    return GreetingResult.failure(INVALID_INPUT_ERROR);
  }

  /**
   * This method checks if the given letter is in the first half of the alphabet (A-M or a-m).
   *
   * @param name the name to be checked
   * @return true if the letter is in the first half of the alphabet, false otherwise
   */
  private boolean isFirstHalfOfAlphabet(String name) {
    char firstLetter = Character.toLowerCase(name.charAt(0));

    char lowerCaseLetter = Character.toLowerCase(firstLetter);

    return lowerCaseLetter >= 'a' && lowerCaseLetter <= 'm';
  }

  /**
   * This method formats the name to have the first letter capitalized and the rest in lowercase.
   *
   * @param name the name to be formatted
   * @return the formatted name
   */
  private String formatName(String name) {
    if (name == null || name.isEmpty()) {
      return name;
    }
    return Character.toUpperCase(name.charAt(0)) + name.substring(1).toLowerCase();
  }
}
