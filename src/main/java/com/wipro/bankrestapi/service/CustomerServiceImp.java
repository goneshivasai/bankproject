package com.wipro.bankrestapi.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wipro.bankrestapi.entity.CustomerEntity;
import com.wipro.bankrestapi.repository.CustomerRepository;


@Service
public class CustomerServiceImp implements ICustomerService {
	
	@Autowired
	CustomerRepository repo1;

	@Override
	public CustomerEntity addCustomer(CustomerEntity cus) {
		return repo1.save(cus);
	}

	@Override
	public CustomerEntity updateCustomer(CustomerEntity cus) {
		return repo1.save(cus);
	}

	@Override
	public CustomerEntity getByCid(Long cid) {
		return repo1.findById(cid).orElse(null);
	}

	@Override
	public void deleteByCid(Long cid) {
		 repo1.deleteById(cid);
	}

	@Override
	public List<CustomerEntity> getAllCustomers() {
		return repo1.findAll();
	}

}
