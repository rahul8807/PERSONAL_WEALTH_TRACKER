package com.finance.tracker.model.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.io.Serializable;
import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiResponse<T> implements Serializable {

  private static final long serialVersionUID = 1L;

  private boolean success;
  private T data;
  private String message;
  private List<String> details;
  private Instant timestamp;

  public ApiResponse() {
    this.timestamp = Instant.now();
  }

  public ApiResponse(boolean success, T data, String message) {
    this.success = success;
    this.data = data;
    this.message = message;
    this.timestamp = Instant.now();
  }

  public ApiResponse(boolean success, T data, String message, List<String> details) {
    this.success = success;
    this.data = data;
    this.message = message;
    this.details = details;
    this.timestamp = Instant.now();
  }

  public ApiResponse(boolean success, T data, String message, List<String> details, Instant timestamp) {
    this.success = success;
    this.data = data;
    this.message = message;
    this.details = details;
    this.timestamp = timestamp;
  }

  public boolean isSuccess() {
    return success;
  }

  public void setSuccess(boolean success) {
    this.success = success;
  }

  public T getData() {
    return data;
  }

  public void setData(T data) {
    this.data = data;
  }

  public String getMessage() {
    return message;
  }

  public void setMessage(String message) {
    this.message = message;
  }

  public List<String> getDetails() {
    return details;
  }

  public void setDetails(List<String> details) {
    this.details = details;
  }

  public Instant getTimestamp() {
    return timestamp;
  }

  public void setTimestamp(Instant timestamp) {
    this.timestamp = timestamp;
  }
}
