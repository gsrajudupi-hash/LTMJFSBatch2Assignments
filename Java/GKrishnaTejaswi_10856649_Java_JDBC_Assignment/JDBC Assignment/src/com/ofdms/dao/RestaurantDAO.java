package com.ofdms.dao;

import com.ofdms.model.Restaurant;

import com.ofdms.util.DBConnection;

import java.sql.*;

import java.util.ArrayList;

import java.util.List;

public class RestaurantDAO {

	public List<Restaurant> getAllActiveRestaurants() {

		List<Restaurant> list = new ArrayList<>();

		String sql = "SELECT * FROM Restaurant WHERE is_active = 1";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(sql);

				ResultSet rs = ps.executeQuery()) {

			while (rs.next()) {

				Restaurant r = new Restaurant();

				r.setRestaurantId(rs.getInt("restaurant_id"));

				r.setName(rs.getString("name"));

				r.setAddress(rs.getString("address"));

				r.setContactNumber(rs.getString("contact_number"));

				r.setActive(rs.getBoolean("is_active"));

				r.setAvgRating(rs.getDouble("avg_rating"));

				list.add(r);

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}

		return list;

	}

	// JOIN example: Restaurant + Menu count

	public void showRestaurantWithMenuCount() {

		String sql = """

				SELECT r.restaurant_id, r.name, COUNT(m.item_id) AS item_count

				FROM Restaurant r

				LEFT JOIN Menu_Item m ON r.restaurant_id = m.restaurant_id

				GROUP BY r.restaurant_id, r.name

				""";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(sql);

				ResultSet rs = ps.executeQuery()) {

			System.out.println("\nRestaurant | Total Menu Items");

			System.out.println("-----------------------------");

			while (rs.next()) {

				System.out.printf("%-20s | %d%n", rs.getString("name"), rs.getInt("item_count"));

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}

	}

	// Aggregate example

	public void showRestaurantSales() {

		String sql = """

				SELECT r.name, COALESCE(SUM(o.final_amount), 0) AS total_sales

				FROM Restaurant r

				LEFT JOIN Orders o ON r.restaurant_id = o.restaurant_id AND o.status = 'DELIVERED'

				GROUP BY r.restaurant_id, r.name

				ORDER BY total_sales DESC

				""";

		try (Connection con = DBConnection.getConnection();

				PreparedStatement ps = con.prepareStatement(sql);

				ResultSet rs = ps.executeQuery()) {

			System.out.println("\nRestaurant Sales Report");

			System.out.println("-----------------------");

			while (rs.next()) {

				System.out.printf("%-20s : ₹%.2f%n", rs.getString("name"), rs.getDouble("total_sales"));

			}

		} catch (SQLException e) {

			e.printStackTrace();

		}

	}

}
