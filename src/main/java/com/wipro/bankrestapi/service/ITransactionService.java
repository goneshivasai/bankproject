package com.wipro.bankrestapi.service;

import java.util.List;

import com.wipro.bankrestapi.entity.TransactionEntity;

public interface ITransactionService {
	
	public TransactionEntity addTransaction(TransactionEntity tns);
	
	public TransactionEntity updateTransaction(TransactionEntity tns);
	
	public TransactionEntity getByTid(Long tid);
	
	public void deleteByTid(Long tid);
	
	public List<TransactionEntity> getAllTransactions();

}
