package com.finance.tracker.controller;

import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.ApiResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.User;
import com.finance.tracker.repository.UserRepository;
import com.finance.tracker.security.UserPrincipal;
import com.finance.tracker.service.AccountService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/accounts")
public class AccountController {

  private static final Logger log = LoggerFactory.getLogger(AccountController.class);
  private static final String DEFAULT_PASSWORD_HASH = "SYSTEM_AUTH";

  private final AccountService accountService;
  @Autowired(required = false)
  private UserRepository userRepository;

  public AccountController(AccountService accountService) {
    this.accountService = accountService;
  }

  @PostMapping
  public ResponseEntity<ApiResponse<AccountResponse>> createAccount(
      @Valid @RequestBody CreateAccountRequest request,
      @AuthenticationPrincipal Object principal) {

    Long userId = resolveUserId(principal);
    if (userId == null) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
          .body(new ApiResponse<>(false, null, "Unauthorized"));
    }

    AccountResponse response = accountService.create(userId, request);
    log.info("Account created by user: {}", userId);
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(new ApiResponse<>(true, response, "Account created successfully"));
  }

  @GetMapping
  public ResponseEntity<ApiResponse<Page<AccountResponse>>> getAllAccounts(
      @RequestParam(defaultValue = "0") int page,
      @RequestParam(defaultValue = "20") int size,
      @RequestParam(defaultValue = "createdAt,desc") String sort,
      @AuthenticationPrincipal Object principal) {

    Long userId = resolveUserId(principal);
    if (userId == null) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
          .body(new ApiResponse<>(false, null, "Unauthorized"));
    }

    Pageable pageable = PageRequest.of(page, size, parseSort(sort));
    Page<AccountResponse> accounts = accountService.getByUser(userId, pageable);

    log.info("Retrieved {} accounts for user: {}", accounts.getNumberOfElements(), userId);
    return ResponseEntity.ok(new ApiResponse<>(true, accounts, "Accounts retrieved successfully"));
  }

  @GetMapping("/{id}")
  public ResponseEntity<ApiResponse<AccountResponse>> getAccountById(
      @PathVariable Long id,
      @AuthenticationPrincipal Object principal) {

    Long userId = resolveUserId(principal);
    if (userId == null) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
          .body(new ApiResponse<>(false, null, "Unauthorized"));
    }

    AccountResponse response = accountService.getById(userId, id);
    log.info("Retrieved account: {} for user: {}", id, userId);
    return ResponseEntity.ok(new ApiResponse<>(true, response, "Account retrieved successfully"));
  }

  @PutMapping("/{id}")
  public ResponseEntity<ApiResponse<AccountResponse>> updateAccount(
      @PathVariable Long id,
      @Valid @RequestBody UpdateAccountRequest request,
      @AuthenticationPrincipal Object principal) {

    Long userId = resolveUserId(principal);
    if (userId == null) {
      return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
          .body(new ApiResponse<>(false, null, "Unauthorized"));
    }

    AccountResponse response = accountService.update(userId, id, request);
    log.info("Account updated: {} for user: {}", id, userId);
    return ResponseEntity.ok(new ApiResponse<>(true, response, "Account updated successfully"));
  }

  private Sort parseSort(String sortParam) {
    String[] parts = sortParam.split(",");
    Sort.Direction direction = "desc".equalsIgnoreCase(parts.length > 1 ? parts[1] : "")
        ? Sort.Direction.DESC
        : Sort.Direction.ASC;
    return Sort.by(direction, parts[0]);
  }

  private Long resolveUserId(Object principal) {
    if (principal == null) {
      return null;
    }

    if (principal instanceof UserPrincipal userPrincipal) {
      return userPrincipal.getId();
    }

    if (principal instanceof UserDetails userDetails) {
      User user = findOrCreateUserByUsername(userDetails.getUsername());
      return user != null ? user.getId() : null;
    }

    if (principal instanceof String username) {
      User user = findOrCreateUserByUsername(username);
      return user != null ? user.getId() : null;
    }

    return null;
  }

  private User findOrCreateUserByUsername(String username) {
    if (userRepository == null) {
      return null;
    }
    String normalizedEmail = normalizeUsernameToEmail(username);
    return userRepository.findByEmailAndIsDeletedFalse(normalizedEmail)
        .orElseGet(() -> userRepository.save(new User(normalizedEmail, DEFAULT_PASSWORD_HASH)));
  }

  private String normalizeUsernameToEmail(String username) {
    if (username == null || username.isBlank()) {
      return "anonymous@local.dev";
    }
    return username.contains("@") ? username : username + "@local.dev";
  }
}
