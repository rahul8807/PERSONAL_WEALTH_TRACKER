package com.finance.tracker.service;

import com.finance.tracker.exception.DuplicateResourceException;
import com.finance.tracker.exception.ResourceNotFoundException;
import com.finance.tracker.mapper.AccountMapper;
import com.finance.tracker.model.dto.AccountResponse;
import com.finance.tracker.model.dto.CreateAccountRequest;
import com.finance.tracker.model.dto.UpdateAccountRequest;
import com.finance.tracker.model.entity.Account;
import com.finance.tracker.repository.AccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AccountService {

  private static final Logger log = LoggerFactory.getLogger(AccountService.class);

  private final AccountRepository accountRepository;
  private final AccountMapper accountMapper;

  public AccountService(AccountRepository accountRepository, AccountMapper accountMapper) {
    this.accountRepository = accountRepository;
    this.accountMapper = accountMapper;
  }

  public AccountResponse create(Long userId, CreateAccountRequest request) {
    // Validate unique account name per user
    if (accountRepository.existsByUserIdAndNameAndIsDeletedFalse(userId, request.getName())) {
      throw new DuplicateResourceException("Account name already exists for this user");
    }

    Account account = accountMapper.toEntity(request);
    account.setUserId(userId);
    account.setIsActive(true);
    account.setIsDeleted(false);

    Account saved = accountRepository.save(account);
    log.info("Account created: id={}, userId={}, name={}", saved.getId(), userId, saved.getName());
    return accountMapper.toResponse(saved);
  }

  public AccountResponse update(Long userId, Long accountId, UpdateAccountRequest request) {
    Account account = accountRepository.findByIdAndUserIdAndIsDeletedFalse(accountId, userId)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found"));

    accountMapper.updateEntityFromRequest(request, account);
    Account updated = accountRepository.save(account);
    log.info("Account updated: id={}, userId={}", updated.getId(), userId);
    return accountMapper.toResponse(updated);
  }

  @Transactional(readOnly = true)
  public Page<AccountResponse> getByUser(Long userId, Pageable pageable) {
    Page<Account> accounts = accountRepository.findByUserIdAndIsDeletedFalse(userId, pageable);
    return accounts.map(accountMapper::toResponse);
  }

  @Transactional(readOnly = true)
  public AccountResponse getById(Long userId, Long accountId) {
    Account account = accountRepository.findByIdAndUserIdAndIsDeletedFalse(accountId, userId)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
    return accountMapper.toResponse(account);
  }

  @Transactional(readOnly = true)
  public Account getAccountInternal(Long accountId) {
    return accountRepository.findById(accountId)
        .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
  }
}
