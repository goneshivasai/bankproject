package com.wipro.bankrestapi.service;

import java.util.List;

import com.wipro.bankrestapi.entity.CustomerEntity;

public interface ICustomerService {
	
	public CustomerEntity addCustomer(CustomerEntity cus);
	
	public CustomerEntity updateCustomer(CustomerEntity cus);
	
	public CustomerEntity getByCid(Long cid);
	
	public void deleteByCid(Long cid);
	
	public List<CustomerEntity> getAllCustomers();

	

}
