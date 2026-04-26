package com.finance.tracker.model.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class UpdateAccountRequest {

  @Size(min = 1, max = 100, message = "Account name must be between 1 and 100 characters")
  private String name;

  @Size(min = 3, max = 3, message = "Currency code must be exactly 3 characters (ISO 4217)")
  private String currency;

  @DecimalMin(value = "-999999999.99", message = "Balance must be greater than or equal to -999999999.99")
  @DecimalMax(value = "999999999.99", message = "Balance must be less than or equal to 999999999.99")
  private BigDecimal currentBalance;

  private Boolean isActive;

  public UpdateAccountRequest() {}

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }

  public BigDecimal getCurrentBalance() {
    return currentBalance;
  }

  public void setCurrentBalance(BigDecimal currentBalance) {
    this.currentBalance = currentBalance;
  }

  public Boolean getIsActive() {
    return isActive;
  }

  public void setIsActive(Boolean isActive) {
    this.isActive = isActive;
  }
}
