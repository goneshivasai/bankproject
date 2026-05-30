package com.wipro.bankrestapi.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.bankrestapi.entity.AccountEntity;
import com.wipro.bankrestapi.repository.AccountRepository;


@Service
public class AccountServiceImp implements IAccountService {
	
	@Autowired
	AccountRepository repo;

	@Override
	public AccountEntity addAccount(AccountEntity acc) {
		return repo.save(acc);
		
	}

	@Override
	public AccountEntity updateAccount(AccountEntity acc) {
		return repo.save(acc);
	}

	@Override
	public AccountEntity getByAid(Long aid) {
		return repo.findById(aid).orElse(null);
	}

	@Override
	public void deleteByAid(Long aid) {
		repo.deleteById(aid);
	}

	@Override
	public List<AccountEntity> getAllAccounts() {
		return repo.findAll();
	}

}
