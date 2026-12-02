package com.jdbc.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import com.jdbc.model.Views.RestaurantRow;

/** Lookup queries on 'restaurant' and 'food_category'. */
public class RestaurantDAO {

    public List<RestaurantRow> findAll(Connection c) throws SQLException {
    	
        String sql = "SELECT restaurant_id, name, city, is_active FROM restaurant ORDER BY restaurant_id";
        List<RestaurantRow> list = new ArrayList<>();
        try (Statement st = c.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new RestaurantRow(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getInt(4) == 1));
            }
        }
        return list;
    }

    public boolean exists(Connection c, int restaurantId) throws SQLException {
    	
        try (PreparedStatement ps = c.prepareStatement("SELECT 1 FROM restaurant WHERE restaurant_id = ?")) {
            ps.setInt(1, restaurantId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public Map<Integer, String> findAllCategories(Connection c) throws SQLException {
    	
        Map<Integer, String> map = new LinkedHashMap<>();
        try (Statement st = c.createStatement();
             ResultSet rs = st.executeQuery("SELECT category_id, name FROM food_category ORDER BY category_id")) {
            while (rs.next()) {
                map.put(rs.getInt(1), rs.getString(2));
            }
        }
        return map;
    }
}
