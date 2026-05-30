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

import com.wipro.bankrestapi.entity.CustomerEntity;
import com.wipro.bankrestapi.service.ICustomerService;

@RestController
@RequestMapping("/api/CustomerEntity")
public class CustomerController {
		
		
		@Autowired
		ICustomerService service;
		
		@PostMapping(value="/addc",consumes ="application/json")
	    public CustomerEntity addCustomer(@RequestBody CustomerEntity cus) {
	        return service.addCustomer(cus);
	    }
	 
	    // Update Account
	    @PutMapping(value="/updatec",consumes="application/json")
	    public CustomerEntity updateCustomer(@RequestBody CustomerEntity cus) {
	        return service.updateCustomer(cus);
	    }
	 
	    // Get Account By Id
	    @GetMapping("/getbycid/{cid}")
	    public CustomerEntity getByCid(@PathVariable Long cid) {
	        return service.getByCid(cid);
	    }
	 
	    // Delete Account
	    @DeleteMapping("/deletebycid/{cid}")
	    public String deleteByCid(@PathVariable Long cid) {
	    	String msg = "";
	        service.deleteByCid(cid);
	        
	        CustomerEntity cus = service.getByCid(cid);
	        if(cus == null) {
	        	msg = "Record Deleted Successfully";
	        }
	        
	        return msg;
	    }
	 
	    // Get All Accounts
	    @GetMapping(value="/getallc",produces = "application/json")
	    public List<CustomerEntity> getAllCustomers() {
	        return service.getAllCustomers();
	    }


}
