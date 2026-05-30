package com.wipro.bankrestapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.wipro.bankrestapi.entity.AccountEntity;


@Repository
public interface AccountRepository extends JpaRepository<AccountEntity,Long> {

}
