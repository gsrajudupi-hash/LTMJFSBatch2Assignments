package com.jdbc.dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.jdbc.model.MenuItem;
import com.jdbc.model.Views.MenuItemView;

/**
 * SQL for 'menu_item' and 'menu_item_price_history', including JOIN queries and
 * batch insert.
 */
public class MenuItemDAO {

	// Three-table JOIN: menu_item + restaurant + food_category
	private static final String VIEW_SELECT = "SELECT m.item_id, r.name AS restaurant, fc.name AS category, m.name, m.price, m.is_veg, m.is_available "
			+ "FROM menu_item m " + "JOIN restaurant r ON r.restaurant_id = m.restaurant_id "
			+ "JOIN food_category fc ON fc.category_id = m.category_id ";

	public int insert(Connection c, MenuItem m) throws SQLException {
		String sql = "INSERT INTO menu_item (restaurant_id, category_id, name, description, price, is_veg) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			bindNewItem(ps, m);
			ps.executeUpdate();
			try (ResultSet keys = ps.getGeneratedKeys()) {
				return keys.next() ? keys.getInt(1) : -1;
			}
		}
	}

	/** BATCH PROCESSING: one round trip for many rows (addBatch / executeBatch). */
	public int batchInsert(Connection c, List<MenuItem> items) throws SQLException {
		String sql = "INSERT INTO menu_item (restaurant_id, category_id, name, description, price, is_veg) "
				+ "VALUES (?, ?, ?, ?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			for (MenuItem m : items) {
				bindNewItem(ps, m);
				ps.addBatch();
			}
			return ps.executeBatch().length;
		}
	}

	private void bindNewItem(PreparedStatement ps, MenuItem m) throws SQLException {
		ps.setInt(1, m.getRestaurantId());
		ps.setInt(2, m.getCategoryId());
		ps.setString(3, m.getName());
		if (m.getDescription() == null || m.getDescription().isBlank()) {
			ps.setNull(4, java.sql.Types.VARCHAR);
		} else {
			ps.setString(4, m.getDescription());
		}
		ps.setBigDecimal(5, m.getPrice());
		ps.setInt(6, m.isVeg() ? 1 : 0);
	}

	/**
	 * @param lockRow true appends FOR UPDATE (row lock inside a transaction); the
	 *                fragment is a constant, not user input.
	 */
	public Optional<MenuItem> findById(Connection c, int itemId, boolean lockRow) throws SQLException {
		String sql = "SELECT item_id, restaurant_id, category_id, name, description, price, is_veg, is_available "
				+ "FROM menu_item WHERE item_id = ?" + (lockRow ? " FOR UPDATE" : "");
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, itemId);
			try (ResultSet rs = ps.executeQuery()) {
				if (!rs.next()) {
					return Optional.empty();
				}
				MenuItem m = new MenuItem();
				m.setItemId(rs.getInt("item_id"));
				m.setRestaurantId(rs.getInt("restaurant_id"));
				m.setCategoryId(rs.getInt("category_id"));
				m.setName(rs.getString("name"));
				m.setDescription(rs.getString("description"));
				m.setPrice(rs.getBigDecimal("price"));
				m.setVeg(rs.getInt("is_veg") == 1);
				m.setAvailable(rs.getInt("is_available") == 1);
				return Optional.of(m);
			}
		}
	}

	public List<MenuItemView> findByRestaurant(Connection c, int restaurantId) throws SQLException {
		String sql = VIEW_SELECT + "WHERE m.restaurant_id = ? ORDER BY fc.name, m.name";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, restaurantId);
			try (ResultSet rs = ps.executeQuery()) {
				return mapViews(rs);
			}
		}
	}

	/** Parameterized query with several parameters: name pattern + price range. */
	public List<MenuItemView> search(Connection c, String keyword, BigDecimal min, BigDecimal max) throws SQLException {
		String sql = VIEW_SELECT
				+ "WHERE m.name LIKE ? AND m.price BETWEEN ? AND ? AND m.is_available = 1 ORDER BY m.price";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setString(1, "%" + keyword + "%");
			ps.setBigDecimal(2, min);
			ps.setBigDecimal(3, max);
			try (ResultSet rs = ps.executeQuery()) {
				return mapViews(rs);
			}
		}
	}

	public int updatePrice(Connection c, int itemId, BigDecimal newPrice) throws SQLException {
		try (PreparedStatement ps = c.prepareStatement("UPDATE menu_item SET price = ? WHERE item_id = ?")) {
			ps.setBigDecimal(1, newPrice);
			ps.setInt(2, itemId);
			return ps.executeUpdate();
		}
	}

	public void insertPriceHistory(Connection c, int itemId, BigDecimal oldPrice, BigDecimal newPrice)
			throws SQLException {
		String sql = "INSERT INTO menu_item_price_history (item_id, old_price, new_price) VALUES (?, ?, ?)";
		try (PreparedStatement ps = c.prepareStatement(sql)) {
			ps.setInt(1, itemId);
			ps.setBigDecimal(2, oldPrice);
			ps.setBigDecimal(3, newPrice);
			ps.executeUpdate();
		}
	}

	private List<MenuItemView> mapViews(ResultSet rs) throws SQLException {
		List<MenuItemView> list = new ArrayList<>();
		while (rs.next()) {
			list.add(new MenuItemView(rs.getInt("item_id"), rs.getString("restaurant"), rs.getString("category"),
					rs.getString("name"), rs.getBigDecimal("price"), rs.getInt("is_veg") == 1,
					rs.getInt("is_available") == 1));
		}
		return list;
	}
}
