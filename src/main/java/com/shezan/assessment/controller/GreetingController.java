package com.shezan.assessment.controller;

import com.shezan.assessment.model.ErrorResponse;
import com.shezan.assessment.model.GreetingResult;
import com.shezan.assessment.model.SuccessResponse;
import com.shezan.assessment.service.GreetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class GreetingController {

  private final GreetingService greetingService;

  /**
   * Endpoint to handle name and return a greeting if the name is in the first half of the alphabet.
   *
   * @param name the name to be checked
   * @return ResponseEntity with either a success message or error response
   */
  @GetMapping("/hello-world")
  public ResponseEntity<?> greetUser(@RequestParam String name) {
    GreetingResult result = greetingService.processGreeting(name);

    if (result.isSuccess()) {
      return ResponseEntity.ok(
          SuccessResponse.builder()
              .message(result.getMessage())
              .build()
      );
    }

    return ResponseEntity.badRequest().body(
        ErrorResponse.builder()
            .error(result.getMessage())
            .build()
    );
  }
}
