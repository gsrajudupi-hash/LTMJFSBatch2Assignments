package com.jdbc.service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.List;
import java.util.regex.Pattern;

import com.jdbc.dao.CustomerDAO;
import com.jdbc.exception.RecordNotFoundException;
import com.jdbc.exception.ValidationException;
import com.jdbc.model.Customer;
import com.jdbc.util.TransactionManager;


public class CustomerService {

	private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	private static final Pattern MOBILE = Pattern.compile("^[0-9]{10,15}$"); // same rule as chk_customer_mobile

	private final CustomerDAO dao = new CustomerDAO();

	public int addCustomer(String fullName, String email, String mobile, String rawPassword) {
		
		validate(fullName, email, mobile);
		if (rawPassword == null || rawPassword.length() < 6) {
			throw new ValidationException("Password must be at least 6 characters.");
		}
		Customer c = new Customer(fullName.trim(), email.trim(), mobile.trim(), sha256(rawPassword));
		return TransactionManager.execute(conn -> dao.insert(conn, c));
	}

	public List<Customer> getAll() {
		return TransactionManager.execute(dao::findAll);
	}

	public Customer getById(int id) {
		return TransactionManager.execute(conn -> dao.findById(conn, id)
				.orElseThrow(() -> new RecordNotFoundException("No customer found with id " + id)));
	}

	public List<Customer> searchByName(String keyword) {
		return TransactionManager.execute(conn -> dao.searchByName(conn, keyword));
	}

	public void update(Customer c) {
		
		validate(c.getFullName(), c.getEmail(), c.getMobile());
		int rows = TransactionManager.execute(conn -> dao.update(conn, c));
		if (rows == 0) {
			throw new RecordNotFoundException("No customer found with id " + c.getCustomerId());
		}
	}

	public void delete(int id) {
		
		int rows = TransactionManager.execute(conn -> dao.delete(conn, id));
		if (rows == 0) {
			throw new RecordNotFoundException("No customer found with id " + id);
		}
	}

	private void validate(String name, String email, String mobile) {
		
		if (name == null || name.isBlank()) {
			throw new ValidationException("Full name is required.");
		}
		if (email == null || !EMAIL.matcher(email.trim()).matches()) {
			throw new ValidationException("Email address is not valid.");
		}
		if (mobile == null || !MOBILE.matcher(mobile.trim()).matches()) {
			throw new ValidationException("Mobile must be 10 to 15 digits.");
		}
	}

	/** Demo-level hashing. A real system should use bcrypt/argon2 with a salt. */
	private static String sha256(String text) {
		try {
			byte[] digest = MessageDigest.getInstance("SHA-256").digest(text.getBytes(StandardCharsets.UTF_8));
			return HexFormat.of().formatHex(digest);
		} catch (NoSuchAlgorithmException e) {
			throw new IllegalStateException("SHA-256 not available", e);
		}
	}
}
