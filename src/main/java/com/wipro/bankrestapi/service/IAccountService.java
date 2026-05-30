package com.wipro.bankrestapi.service;

import java.util.List;

import com.wipro.bankrestapi.entity.AccountEntity;

public interface IAccountService {
	
	public AccountEntity addAccount(AccountEntity acc);
	
	public  AccountEntity updateAccount(AccountEntity acc);
	
	public AccountEntity getByAid(Long aid);
	
	public void deleteByAid(Long aid);
	
	public List<AccountEntity> getAllAccounts();


}
