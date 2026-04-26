package com.finance.tracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.Account;
import com.finance.tracker.model.entity.AccountType;
import com.finance.tracker.model.entity.User;
import com.finance.tracker.repository.AccountRepository;
import com.finance.tracker.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

import static org.hamcrest.Matchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class AccountControllerIntegrationTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private UserRepository userRepository;

  @Autowired
  private AccountRepository accountRepository;

  private User user;
  private Long userId;
  private String userEmail = "integration@example.com";

  @BeforeEach
  void setUp() {
    accountRepository.deleteAll();
    userRepository.deleteAll();

    user = new User(userEmail, "hashedPassword123");
    userRepository.save(user);
    userId = user.getId();
  }

  @Test
  void createAccount_authenticated_succeeds() throws Exception {
    CreateAccountRequest request = new CreateAccountRequest();
    request.setName("Integration Checking");
    request.setType(AccountType.BANK);
    request.setCurrency("USD");
    request.setCurrentBalance(new BigDecimal("5000.00"));
    request.setIsActive(true);

    mockMvc.perform(post("/api/v1/accounts")
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.name", is("Integration Checking")))
        .andExpect(jsonPath("$.data.type", is("BANK")))
        .andExpect(jsonPath("$.data.currentBalance", is(5000.00)))
        .andExpect(jsonPath("$.message", containsString("created successfully")));
  }

  @Test
  void createDuplicateAccount_fails() throws Exception {
    CreateAccountRequest request = new CreateAccountRequest();
    request.setName("Duplicate Savings");
    request.setType(AccountType.BANK);
    request.setCurrency("USD");
    request.setCurrentBalance(new BigDecimal("1000.00"));
    request.setIsActive(true);

    // Create first account
    mockMvc.perform(post("/api/v1/accounts")
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isCreated());

    // Try to create duplicate
    mockMvc.perform(post("/api/v1/accounts")
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(request)))
        .andExpect(status().isConflict())
        .andExpect(jsonPath("$.success", is(false)))
        .andExpect(jsonPath("$.message", is("Duplicate resource")))
        .andExpect(jsonPath("$.details", hasItem(containsString("already exists"))));
  }

  @Test
  void listAccounts_returnsAll() throws Exception {
    // Create multiple accounts
    for (int i = 1; i <= 3; i++) {
      Account account = new Account(userId, "Account " + i, AccountType.BANK, "USD",
          new BigDecimal("1000.00"));
      accountRepository.save(account);
    }

    mockMvc.perform(get("/api/v1/accounts")
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .param("page", "0")
        .param("size", "20"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.content", hasSize(3)))
        .andExpect(jsonPath("$.data.totalElements", is(3)));
  }

  @Test
  void getAccountById_ownAccount_succeeds() throws Exception {
    Account account = new Account(userId, "Get Test Account", AccountType.CREDIT_CARD, "USD",
        new BigDecimal("2500.00"));
    Account saved = accountRepository.save(account);

    mockMvc.perform(get("/api/v1/accounts/{id}", saved.getId())
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER"))))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.id", is(saved.getId().intValue())))
        .andExpect(jsonPath("$.data.name", is("Get Test Account")));
  }

  @Test
  void getAccountById_otherUserAccount_notFound() throws Exception {
    User otherUser = new User("other@example.com", "password");
    User savedOther = userRepository.save(otherUser);

    Account account = new Account(savedOther.getId(), "Other User Account", AccountType.WALLET,
        "USD", new BigDecimal("500.00"));
    Account saved = accountRepository.save(account);

    mockMvc.perform(get("/api/v1/accounts/{id}", saved.getId())
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER"))))
        .andExpect(status().isNotFound())
        .andExpect(jsonPath("$.success", is(false)))
        .andExpect(jsonPath("$.message", is("Resource not found")));
  }

  @Test
  void updateAccount_validRequest_succeeds() throws Exception {
    Account account = new Account(userId, "Update Test", AccountType.INVESTMENT, "EUR",
        new BigDecimal("10000.00"));
    Account saved = accountRepository.save(account);

    UpdateAccountRequest updateRequest = new UpdateAccountRequest();
    updateRequest.setName("Updated Investment");
    updateRequest.setCurrentBalance(new BigDecimal("12000.00"));

    mockMvc.perform(put("/api/v1/accounts/{id}", saved.getId())
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(updateRequest)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.name", is("Updated Investment")))
        .andExpect(jsonPath("$.data.currentBalance", is(12000.00)))
        .andExpect(jsonPath("$.message", containsString("updated successfully")));
  }

  @Test
  void updateAccount_invalidValidation_fails() throws Exception {
    Account account = new Account(userId, "Invalid Test", AccountType.BANK, "USD",
        new BigDecimal("1000.00"));
    Account saved = accountRepository.save(account);

    UpdateAccountRequest updateRequest = new UpdateAccountRequest();
    updateRequest.setCurrency("INVALID"); // Invalid: must be 3 chars

    mockMvc.perform(put("/api/v1/accounts/{id}", saved.getId())
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(updateRequest)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.success", is(false)))
        .andExpect(jsonPath("$.details", hasItem(containsString("currency"))));
  }

  @Test
  void pagination_respectsPageSize() throws Exception {
    for (int i = 1; i <= 5; i++) {
      Account account = new Account(userId, "Pagination Account " + i, AccountType.BANK, "USD",
          new BigDecimal("1000.00"));
      accountRepository.save(account);
    }

    mockMvc.perform(get("/api/v1/accounts")
        .with(user(userEmail).authorities(new SimpleGrantedAuthority("ROLE_USER")))
        .param("page", "0")
        .param("size", "2"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.data.content", hasSize(2)))
        .andExpect(jsonPath("$.data.totalElements", is(5)))
        .andExpect(jsonPath("$.data.totalPages", is(3)))
        .andExpect(jsonPath("$.data.number", is(0)));
  }
}
