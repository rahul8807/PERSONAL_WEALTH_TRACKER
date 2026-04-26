package com.finance.tracker.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.ApiResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.AccountType;
import com.finance.tracker.security.UserPrincipal;
import com.finance.tracker.service.AccountService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AccountController.class)
class AccountControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @MockBean
  private AccountService accountService;

  private Long userId;
  private Long accountId;
  private UserPrincipal userPrincipal;
  private CreateAccountRequest createRequest;
  private AccountResponse accountResponse;

  @BeforeEach
  void setUp() {
    userId = 1L;
    accountId = 10L;

    userPrincipal = new UserPrincipal(userId, "test@example.com", "ROLE_USER");

    createRequest = new CreateAccountRequest();
    createRequest.setName("My Checking");
    createRequest.setType(AccountType.BANK);
    createRequest.setCurrency("USD");
    createRequest.setCurrentBalance(new BigDecimal("1000.00"));
    createRequest.setIsActive(true);

    accountResponse = new AccountResponse(accountId, userId, "My Checking", AccountType.BANK,
        "USD", new BigDecimal("1000.00"), true, LocalDateTime.now(), LocalDateTime.now());
  }

  @Test
  void createAccount_validRequest_returns201AndAccount() throws Exception {
    when(accountService.create(userId, createRequest)).thenReturn(accountResponse);

    mockMvc.perform(post("/api/v1/accounts")
        .with(user(userPrincipal))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(createRequest)))
        .andExpect(status().isCreated())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.id", is(10)))
        .andExpect(jsonPath("$.data.name", is("My Checking")))
        .andExpect(jsonPath("$.message", containsString("created successfully")));

    verify(accountService).create(userId, createRequest);
  }

  @Test
  void createAccount_unauthenticated_returns401() throws Exception {
    mockMvc.perform(post("/api/v1/accounts")
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(createRequest)))
        .andExpect(status().isUnauthorized());

    verify(accountService, never()).create(anyLong(), any());
  }

  @Test
  void createAccount_invalidRequest_returns400() throws Exception {
    CreateAccountRequest invalidRequest = new CreateAccountRequest();
    invalidRequest.setName(""); // Invalid: blank name

    mockMvc.perform(post("/api/v1/accounts")
        .with(user(userPrincipal))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(invalidRequest)))
        .andExpect(status().isBadRequest())
        .andExpect(jsonPath("$.success", is(false)))
        .andExpect(jsonPath("$.details", hasItem(containsString("name"))));

    verify(accountService, never()).create(anyLong(), any());
  }

  @Test
  void getAccounts_authenticated_returns200AndList() throws Exception {
    List<AccountResponse> accounts = List.of(accountResponse);
    Page<AccountResponse> page = new PageImpl<>(accounts, PageRequest.of(0, 20), 1);

    when(accountService.getByUser(eq(userId), any())).thenReturn(page);

    mockMvc.perform(get("/api/v1/accounts")
        .with(user(userPrincipal))
        .param("page", "0")
        .param("size", "20"))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.content", hasSize(1)))
        .andExpect(jsonPath("$.data.content[0].id", is(10)))
        .andExpect(jsonPath("$.message", containsString("Accounts retrieved")));

    verify(accountService).getByUser(eq(userId), any());
  }

  @Test
  void getAccountById_ownAccount_returns200() throws Exception {
    when(accountService.getById(userId, accountId)).thenReturn(accountResponse);

    mockMvc.perform(get("/api/v1/accounts/{id}", accountId)
        .with(user(userPrincipal)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.id", is(10)))
        .andExpect(jsonPath("$.data.name", is("My Checking")));

    verify(accountService).getById(userId, accountId);
  }

  @Test
  void updateAccount_validRequest_returns200AndUpdated() throws Exception {
    UpdateAccountRequest updateRequest = new UpdateAccountRequest();
    updateRequest.setName("Updated Checking");

    AccountResponse updatedResponse = new AccountResponse(accountId, userId, "Updated Checking",
        AccountType.BANK, "USD", new BigDecimal("1000.00"), true,
        LocalDateTime.now(), LocalDateTime.now());

    when(accountService.update(userId, accountId, updateRequest))
        .thenReturn(updatedResponse);

    mockMvc.perform(put("/api/v1/accounts/{id}", accountId)
        .with(user(userPrincipal))
        .with(csrf())
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(updateRequest)))
        .andExpect(status().isOk())
        .andExpect(jsonPath("$.success", is(true)))
        .andExpect(jsonPath("$.data.name", is("Updated Checking")))
        .andExpect(jsonPath("$.message", containsString("updated successfully")));

    verify(accountService).update(userId, accountId, updateRequest);
  }
}
