package com.ofdms.service;

import com.ofdms.dao.CustomerDAO;

import com.ofdms.model.Customer;

import java.util.List;

public class CustomerService {

	private final CustomerDAO dao = new CustomerDAO();

	public boolean addCustomer(Customer c) {
		return dao.addCustomer(c);
	}

	public List<Customer> getAll() {
		return dao.getAllCustomers();
	}

	public Customer find(int id) {
		return dao.findById(id);
	}

	public boolean update(Customer c) {
		return dao.updateCustomer(c);
	}

	public boolean delete(int id) {
		return dao.deleteCustomer(id);
	}

}
