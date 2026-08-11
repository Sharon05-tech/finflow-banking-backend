package com.finflow.finflow.repository;

import com.finflow.finflow.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}