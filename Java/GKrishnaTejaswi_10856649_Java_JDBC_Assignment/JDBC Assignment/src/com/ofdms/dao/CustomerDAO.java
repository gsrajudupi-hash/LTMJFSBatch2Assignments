package com.ofdms.dao;

import com.ofdms.model.Customer;
import com.ofdms.util.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CustomerDAO {

	public boolean addCustomer(Customer c) {
		String sql = "INSERT INTO Customer (name, email, mobile, password_hash, is_active) VALUES (?, ?, ?, ?, ?)";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, c.getName());
			ps.setString(2, c.getEmail());
			ps.setString(3, c.getMobile());
			ps.setString(4, "default_hash");
			ps.setBoolean(5, true);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			handleSQLException(e);
			return false;
		}
	}

	// 2. SELECT ALL
	public List<Customer> getAllCustomers() {
		List<Customer> list = new ArrayList<>();
		String sql = "SELECT customer_id, name, email, mobile, is_active FROM Customer";
		try (Connection con = DBConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(sql);
				ResultSet rs = ps.executeQuery()) {
			while (rs.next()) {
				Customer c = new Customer();
				c.setCustomerId(rs.getInt("customer_id"));
				c.setName(rs.getString("name"));
				c.setEmail(rs.getString("email"));
				c.setMobile(rs.getString("mobile"));
				c.setActive(rs.getBoolean("is_active"));
				list.add(c);
			}
		} catch (SQLException e) {
			handleSQLException(e);
		}
		return list;
	}

	// 3. FIND BY PRIMARY KEY (PreparedStatement)
	public Customer findById(int id) {
		String sql = "SELECT customer_id, name, email, mobile, is_active FROM Customer WHERE customer_id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					Customer c = new Customer();
					c.setCustomerId(rs.getInt("customer_id"));
					c.setName(rs.getString("name"));
					c.setEmail(rs.getString("email"));
					c.setMobile(rs.getString("mobile"));
					c.setActive(rs.getBoolean("is_active"));
					return c;
				}
			}
		} catch (SQLException e) {
			handleSQLException(e);
		}
		return null;
	}

	// 4. UPDATE (PreparedStatement)
	public boolean updateCustomer(Customer c) {
		String sql = "UPDATE Customer SET name=?, email=?, mobile=? WHERE customer_id=?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setString(1, c.getName());
			ps.setString(2, c.getEmail());
			ps.setString(3, c.getMobile());
			ps.setInt(4, c.getCustomerId());
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			handleSQLException(e);
			return false;
		}
	}

	// 5. DELETE (PreparedStatement)
	public boolean deleteCustomer(int id) {
		String sql = "DELETE FROM Customer WHERE customer_id = ?";
		try (Connection con = DBConnection.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {
			ps.setInt(1, id);
			return ps.executeUpdate() > 0;
		} catch (SQLException e) {
			handleSQLException(e);
			return false;
		}
	}

	private void handleSQLException(SQLException e) {
		System.err.println("SQL Error: " + e.getMessage());
		System.err.println("SQL State: " + e.getSQLState());
		System.err.println("Error Code: " + e.getErrorCode());
	}
}