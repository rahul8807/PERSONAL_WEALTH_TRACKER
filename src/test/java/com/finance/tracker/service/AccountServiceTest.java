package com.finance.tracker.service;

import com.finance.tracker.exception.DuplicateResourceException;
import com.finance.tracker.exception.ResourceNotFoundException;
import com.finance.tracker.mapper.AccountMapper;
import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.Account;
import com.finance.tracker.model.entity.AccountType;
import com.finance.tracker.repository.AccountRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceTest {

  @Mock
  private AccountRepository accountRepository;

  @Mock
  private AccountMapper accountMapper;

  @InjectMocks
  private AccountService accountService;

  private Long userId;
  private Long accountId;
  private CreateAccountRequest createRequest;
  private Account account;
  private AccountResponse accountResponse;

  @BeforeEach
  void setUp() {
    userId = 1L;
    accountId = 10L;

    createRequest = new CreateAccountRequest();
    createRequest.setName("My Checking");
    createRequest.setType(AccountType.BANK);
    createRequest.setCurrency("USD");
    createRequest.setCurrentBalance(new BigDecimal("1000.00"));
    createRequest.setIsActive(true);

    account = new Account(userId, "My Checking", AccountType.BANK, "USD", new BigDecimal("1000.00"));
    account.setId(accountId);
    account.setCreatedAt(LocalDateTime.now());
    account.setUpdatedAt(LocalDateTime.now());

    accountResponse = new AccountResponse(accountId, userId, "My Checking", AccountType.BANK,
        "USD", new BigDecimal("1000.00"), true, account.getCreatedAt(), account.getUpdatedAt());
  }

  @Test
  void create_validRequest_savesAndReturnsAccount() {
    when(accountRepository.existsByUserIdAndNameAndIsDeletedFalse(userId, "My Checking"))
        .thenReturn(false);
    when(accountMapper.toEntity(createRequest)).thenReturn(account);
    when(accountRepository.save(any(Account.class))).thenReturn(account);
    when(accountMapper.toResponse(account)).thenReturn(accountResponse);

    AccountResponse result = accountService.create(userId, createRequest);

    assertThat(result).isNotNull();
    assertThat(result.getId()).isEqualTo(accountId);
    assertThat(result.getName()).isEqualTo("My Checking");
    verify(accountRepository).save(any(Account.class));
    verify(accountRepository).existsByUserIdAndNameAndIsDeletedFalse(userId, "My Checking");
  }

  @Test
  void create_duplicateName_throwsDuplicateResourceException() {
    when(accountRepository.existsByUserIdAndNameAndIsDeletedFalse(userId, "My Checking"))
        .thenReturn(true);

    assertThatThrownBy(() -> accountService.create(userId, createRequest))
        .isInstanceOf(DuplicateResourceException.class)
        .hasMessageContaining("Account name already exists");

    verify(accountRepository, never()).save(any());
  }

  @Test
  void update_validRequest_updatesAndReturnsAccount() {
    UpdateAccountRequest updateRequest = new UpdateAccountRequest();
    updateRequest.setName("Updated Checking");
    updateRequest.setIsActive(false);

    when(accountRepository.findByIdAndUserIdAndIsDeletedFalse(accountId, userId))
        .thenReturn(Optional.of(account));
    when(accountRepository.save(any(Account.class))).thenReturn(account);
    when(accountMapper.toResponse(account)).thenReturn(accountResponse);

    AccountResponse result = accountService.update(userId, accountId, updateRequest);

    assertThat(result).isNotNull();
    verify(accountMapper).updateEntityFromRequest(updateRequest, account);
    verify(accountRepository).save(account);
  }

  @Test
  void update_accountNotFound_throwsResourceNotFoundException() {
    UpdateAccountRequest updateRequest = new UpdateAccountRequest();
    when(accountRepository.findByIdAndUserIdAndIsDeletedFalse(accountId, userId))
        .thenReturn(Optional.empty());

    assertThatThrownBy(() -> accountService.update(userId, accountId, updateRequest))
        .isInstanceOf(ResourceNotFoundException.class)
        .hasMessageContaining("Account not found");

    verify(accountRepository, never()).save(any());
  }

  @Test
  void getById_validId_returnsAccount() {
    when(accountRepository.findByIdAndUserIdAndIsDeletedFalse(accountId, userId))
        .thenReturn(Optional.of(account));
    when(accountMapper.toResponse(account)).thenReturn(accountResponse);

    AccountResponse result = accountService.getById(userId, accountId);

    assertThat(result).isNotNull();
    assertThat(result.getId()).isEqualTo(accountId);
    verify(accountRepository).findByIdAndUserIdAndIsDeletedFalse(accountId, userId);
  }

  @Test
  void getById_wrongUser_throwsResourceNotFoundException() {
    Long differentUserId = 999L;
    when(accountRepository.findByIdAndUserIdAndIsDeletedFalse(accountId, differentUserId))
        .thenReturn(Optional.empty());

    assertThatThrownBy(() -> accountService.getById(differentUserId, accountId))
        .isInstanceOf(ResourceNotFoundException.class)
        .hasMessageContaining("Account not found");
  }

  @Test
  void getByUser_validUser_returnsPaginatedAccounts() {
    PageRequest pageable = PageRequest.of(0, 20);
    Page<Account> accountPage = new PageImpl<>(List.of(account), pageable, 1);

    when(accountRepository.findByUserIdAndIsDeletedFalse(userId, pageable))
        .thenReturn(accountPage);
    when(accountMapper.toResponse(account)).thenReturn(accountResponse);

    Page<AccountResponse> result = accountService.getByUser(userId, pageable);

    assertThat(result).isNotNull();
    assertThat(result.getContent()).hasSize(1);
    assertThat(result.getContent().get(0).getId()).isEqualTo(accountId);
    verify(accountRepository).findByUserIdAndIsDeletedFalse(userId, pageable);
  }

  @Test
  void getAccountInternal_validId_returnsAccount() {
    when(accountRepository.findById(accountId)).thenReturn(Optional.of(account));

    Account result = accountService.getAccountInternal(accountId);

    assertThat(result).isNotNull();
    assertThat(result.getId()).isEqualTo(accountId);
  }

  @Test
  void getAccountInternal_notFound_throwsResourceNotFoundException() {
    when(accountRepository.findById(accountId)).thenReturn(Optional.empty());

    assertThatThrownBy(() -> accountService.getAccountInternal(accountId))
        .isInstanceOf(ResourceNotFoundException.class)
        .hasMessageContaining("Account not found");
  }
}
