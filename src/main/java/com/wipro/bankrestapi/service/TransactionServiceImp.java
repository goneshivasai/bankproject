package com.wipro.bankrestapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.bankrestapi.entity.TransactionEntity;
import com.wipro.bankrestapi.repository.TransactionRepository;

@Service
public class TransactionServiceImp implements ITransactionService{
	
	@Autowired
	TransactionRepository repo2;

	@Override
	public TransactionEntity addTransaction(TransactionEntity tns) {
		return repo2.save(tns);
	}

	@Override
	public TransactionEntity updateTransaction(TransactionEntity tns) {
		return repo2.save(tns);
	}

	@Override
	public TransactionEntity getByTid(Long tid) {
		return repo2.findById(tid).orElse(null);
	}

	@Override
	public void deleteByTid(Long tid) {
		repo2.deleteById(tid);;
	}

	@Override
	public List<TransactionEntity> getAllTransactions() {
		return repo2.findAll();
	}

}
