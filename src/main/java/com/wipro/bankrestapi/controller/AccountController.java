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

import com.wipro.bankrestapi.entity.AccountEntity;
import com.wipro.bankrestapi.service.IAccountService;

@RestController
@RequestMapping("/api/AccountEntity")
public class AccountController {
	
	
	@Autowired
	IAccountService service;
	
	@PostMapping(value="/add",consumes ="application/json")
    public AccountEntity addAccount(@RequestBody AccountEntity acc) {
        return service.addAccount(acc);
    }
 
    // Update Account
    @PutMapping(value="/update",consumes="application/json")
    public AccountEntity updateAccount(@RequestBody AccountEntity acc) {
        return service.updateAccount(acc);
    }
 
    // Get Account By Id
    @GetMapping("/getbyaid/{aid}")
    public AccountEntity getByAid(@PathVariable Long aid) {
        return service.getByAid(aid);
    }
 
    // Delete Account
    @DeleteMapping("/deletebyaid/{aid}")
    public String deleteByAid(@PathVariable Long aid) {
    	String msg = "";
        service.deleteByAid(aid);
        
        AccountEntity acc = service.getByAid(aid);
        if(acc == null) {
        	msg = "Record Deleted Successfully";
        }
        
        return msg;
    }
 
    // Get All Accounts
    @GetMapping(value="/getall",produces = "application/json")
    public List<AccountEntity> getAllAccounts() {
        return service.getAllAccounts();
    }


}
