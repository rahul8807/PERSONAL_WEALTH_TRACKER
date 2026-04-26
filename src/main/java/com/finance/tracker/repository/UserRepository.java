package com.finance.tracker.repository;

import com.finance.tracker.model.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

  Optional<User> findByEmailAndIsDeletedFalse(String email);

  boolean existsByEmailAndIsDeletedFalse(String email);
}
