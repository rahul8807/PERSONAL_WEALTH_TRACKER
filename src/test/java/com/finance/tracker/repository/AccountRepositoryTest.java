package com.finance.tracker.repository;

import com.finance.tracker.model.entity.Account;
import com.finance.tracker.model.entity.AccountType;
import com.finance.tracker.model.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;

@DataJpaTest
class AccountRepositoryTest {

  @Autowired
  private TestEntityManager entityManager;

  @Autowired
  private AccountRepository accountRepository;

  @Autowired
  private UserRepository userRepository;

  private User user;
  private Account account1;
  private Account account2;

  @BeforeEach
  void setUp() {
    user = new User("test@example.com", "hashedpassword");
    entityManager.persistAndFlush(user);

    account1 = new Account(user.getId(), "Checking", AccountType.BANK, "USD", new BigDecimal("1000.00"));
    account1.setIsDeleted(false);
    entityManager.persistAndFlush(account1);

    account2 = new Account(user.getId(), "Savings", AccountType.BANK, "USD", new BigDecimal("5000.00"));
    account2.setIsDeleted(false);
    entityManager.persistAndFlush(account2);
  }

  @Test
  void findByUserIdAndIsDeletedFalse_returnsAccountsForUser() {
    List<Account> result = accountRepository.findByUserIdAndIsDeletedFalse(user.getId());

    assertThat(result).hasSize(2);
    assertThat(result).contains(account1, account2);
  }

  @Test
  void findByIdAndUserIdAndIsDeletedFalse_correctUser_returnsAccount() {
    Optional<Account> result = accountRepository.findByIdAndUserIdAndIsDeletedFalse(
        account1.getId(), user.getId());

    assertThat(result).isPresent();
    assertThat(result.get().getId()).isEqualTo(account1.getId());
  }

  @Test
  void findByIdAndUserIdAndIsDeletedFalse_wrongUser_returnsEmpty() {
    Long differentUserId = 999L;

    Optional<Account> result = accountRepository.findByIdAndUserIdAndIsDeletedFalse(
        account1.getId(), differentUserId);

    assertThat(result).isEmpty();
  }

  @Test
  void existsByUserIdAndNameAndIsDeletedFalse_duplicate_returnsTrue() {
    boolean exists = accountRepository.existsByUserIdAndNameAndIsDeletedFalse(
        user.getId(), "Checking");

    assertThat(exists).isTrue();
  }

  @Test
  void existsByUserIdAndNameAndIsDeletedFalse_unique_returnsFalse() {
    boolean exists = accountRepository.existsByUserIdAndNameAndIsDeletedFalse(
        user.getId(), "Investment");

    assertThat(exists).isFalse();
  }

  @Test
  void softDelete_isDeletedFlag_excludesFromQueries() {
    account1.setIsDeleted(true);
    entityManager.persistAndFlush(account1);

    List<Account> result = accountRepository.findByUserIdAndIsDeletedFalse(user.getId());

    assertThat(result).hasSize(1);
    assertThat(result).doesNotContain(account1);
    assertThat(result).contains(account2);
  }
}
