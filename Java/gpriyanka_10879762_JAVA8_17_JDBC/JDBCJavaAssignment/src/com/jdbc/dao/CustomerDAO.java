package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.jdbc.model.Customer;

public class CustomerDAO {

	private static final String COLUMNS = "customer_id, full_name, email, mobile, password_hash, is_active, created_at";

	/** INSERT using PreparedStatement; returns the AUTO_INCREMENT id. */
	public int insert(Connection c, Customer cu) throws SQLException {

		String sql = "INSERT INTO customer (full_name, email, mobile, password_hash) VALUES (?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			ps.setString(1, cu.getFullName());
			ps.setString(2, cu.getEmail());
			ps.setString(3, cu.getMobile());
			ps.setString(4, cu.getPasswordHash());
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	/**
	 * SELECT with a plain Statement (no user input, so no parameters are needed).
	 */
	public List<Customer> findAll(Connection c) throws SQLException {

		String sql = "SELECT " + COLUMNS + " FROM customer ORDER BY customer_id";
		List<Customer> list = new ArrayList<>();
		try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
			while (rs.next()) {
				list.add(map(rs));
			}
		}
		return list;
	}

	/** SELECT by primary key (PreparedStatement). */
	public Optional<Customer> findById(Connection c, int id) throws SQLException {

		String sql = "SELECT " + COLUMNS + " FROM customer WHERE customer_id = ?";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				return rs.next() ? Optional.of(map(rs)) : Optional.empty();
			}
		}
	}

	/**
	 * Parameterized LIKE search. The % wildcards are added to the VALUE, never to
	 * the SQL text.
	 */
	public List<Customer> searchByName(Connection c, String keyword) throws SQLException {

		String sql = "SELECT " + COLUMNS + " FROM customer WHERE full_name LIKE ? ORDER BY full_name";
		List<Customer> list = new ArrayList<>();
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, "%" + keyword + "%");
			try (ResultSet rs = ps.executeQuery()) {
				while (rs.next()) {
					list.add(map(rs));
				}
			}
		}
		return list;
	}

	public int update(Connection c, Customer cu) throws SQLException {

		String sql = "UPDATE customer SET full_name = ?, email = ?, mobile = ?, is_active = ? WHERE customer_id = ?";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, cu.getFullName());
			ps.setString(2, cu.getEmail());
			ps.setString(3, cu.getMobile());
			ps.setInt(4, cu.isActive() ? 1 : 0);
			ps.setInt(5, cu.getCustomerId());
			return ps.executeUpdate();
		}
	}

	public int delete(Connection c, int id) throws SQLException {

		try (PreparedStatement ps = c.prepareStatement("DELETE FROM customer WHERE customer_id = ?")) {
			ps.setInt(1, id);
			return ps.executeUpdate();
		}
	}

	private Customer map(ResultSet rs) throws SQLException {

		Customer cu = new Customer();
		cu.setCustomerId(rs.getInt("customer_id"));
		cu.setFullName(rs.getString("full_name"));
		cu.setEmail(rs.getString("email"));
		cu.setMobile(rs.getString("mobile"));
		cu.setPasswordHash(rs.getString("password_hash"));
		cu.setActive(rs.getInt("is_active") == 1);
		cu.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
		return cu;
	}
}
