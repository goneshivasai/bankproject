package com.wipro.bankrestapi.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.wipro.bankrestapi.entity.TransactionEntity;
import com.wipro.bankrestapi.service.ITransactionService;



@RestController
@RequestMapping("/api/TransactionEntity")
public class TransactionController {
	
	
	@Autowired
	ITransactionService service;
	
	@PostMapping(value="/addt",consumes ="application/json")
    public TransactionEntity addTransaction(@RequestBody TransactionEntity tns) {
        return service.addTransaction(tns);
    }
 
    // Update Account
    @PutMapping(value="/updatet",consumes="application/json")
    public TransactionEntity updateTransaction(@RequestBody TransactionEntity tns) {
        return service.updateTransaction(tns);
    }
 
    // Get Account By Id
    @GetMapping("/getbytid/{tid}")
    public TransactionEntity getByTid(@PathVariable Long tid) {
        return service.getByTid(tid);
    }
 
    // Delete Account
    @DeleteMapping("/deletebytid/{tid}")
    public String deleteByTid(@PathVariable Long tid) {
    	String msg = "";
        service.deleteByTid(tid);
        
        TransactionEntity tn = service.getByTid(tid);
        if(tn == null) {
        	msg = "Record Deleted Successfully";
        }
        
        return msg;
    }
 
    // Get All Accounts
    @GetMapping(value="/getallt",produces = "application/json")
    public List<TransactionEntity> getAllTransactions() {
        return service.getAllTransactions();
    }



}
