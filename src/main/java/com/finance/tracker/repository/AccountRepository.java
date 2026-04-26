package com.finance.tracker.repository;

import com.finance.tracker.model.entity.Account;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {

  List<Account> findByUserIdAndIsDeletedFalse(Long userId);

  Page<Account> findByUserIdAndIsDeletedFalse(Long userId, Pageable pageable);

  Optional<Account> findByIdAndUserIdAndIsDeletedFalse(Long id, Long userId);

  boolean existsByUserIdAndNameAndIsDeletedFalse(Long userId, String name);
}
