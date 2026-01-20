package com.shezan.assessment.model;

import lombok.AllArgsConstructor;
import lombok.Builder;

/**
 * ErrorResponse class to represent an error response.
 */
@AllArgsConstructor
@Builder
public class ErrorResponse {

  public String error;
}

