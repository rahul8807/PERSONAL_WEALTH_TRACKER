package com.finance.tracker.model.dto;

import com.finance.tracker.model.entity.AccountType;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public class CreateAccountRequest {

  @NotBlank(message = "Account name is required")
  @Size(min = 1, max = 100, message = "Account name must be between 1 and 100 characters")
  private String name;

  @NotNull(message = "Account type is required")
  private AccountType type;

  @NotBlank(message = "Currency is required")
  @Size(min = 1, max = 3, message = "Currency code must be exactly 3 characters (ISO 4217)")
  private String currency;

  @NotNull(message = "Initial balance is required")
  @DecimalMin(value = "-999999999.99", message = "Balance must be greater than or equal to -999999999.99")
  @DecimalMax(value = "999999999.99", message = "Balance must be less than or equal to 999999999.99")
  private BigDecimal currentBalance;

  @NotNull(message = "Account status is required")
  private Boolean isActive;

  public CreateAccountRequest() {}

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public AccountType getType() {
    return type;
  }

  public void setType(AccountType type) {
    this.type = type;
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
