package com.wipro.bankrestapi.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.Id;

@Entity
public class AccountEntity {
	
	
	@Id
	private Long accountId;
	
	private String accountType;
	private double balance;
	
	
	public AccountEntity() {
		super();
	}


	public AccountEntity(Long accountId, String accountType, double balance) {
		super();
		this.accountId = accountId;
		this.accountType = accountType;
		this.balance = balance;
	}


	public Long getAccountId() {
		return accountId;
	}


	public void setAccountId(Long accountId) {
		this.accountId = accountId;
	}


	public String getAccountType() {
		return accountType;
	}


	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}


	public double getBalance() {
		return balance;
	}


	public void setBalance(double balance) {
		this.balance = balance;
	}


	@Override
	public String toString() {
		return "AccountEntity [accountId=" + accountId + ", accountType=" + accountType + ", balance=" + balance + "]";
	}
	
	
	
	

}
