package dao;

/**
 * Author  : Pawan Kumar
 * Date    : 05-12-2026
 * Time    : 18:10
 * Project : FoodDeliveryJDBC
 *
 */

import model.OrderDetails;
import util.DBConnection;

import java.math.BigDecimal;
import java.sql.*;
import java.util.*;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public List<OrderDetails> getOrderDetails() {

        List<OrderDetails> orders = new ArrayList<>();

        String sql = """
                SELECT
                    o.order_id,
                    CONCAT(c.first_name, ' ', c.last_name)
                        AS customer_name,
                    r.name AS restaurant_name,
                    o.ordertime,
                    o.final_amount
                FROM orders o
                JOIN customer c
                    ON o.customer_id = c.customer_id
                JOIN restaurant r
                    ON o.restaurant_id = r.restaurant_id
                """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                OrderDetails order = new OrderDetails(
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getString("restaurant_name"),
                        rs.getTimestamp("ordertime")
                                .toLocalDateTime(),
                        rs.getDouble("final_amount")
                );

                orders.add(order);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error retrieving order details", e
            );
        }

        return orders;
    }

    @Override
    public Map<String, Double> getRestaurantRevenue() {

        Map<String, Double> revenueMap = new LinkedHashMap<>();

        String sql = """
            SELECT
                r.name AS restaurant_name,
                COALESCE(SUM(o.final_amount), 0) AS total_revenue
            FROM restaurant r
            LEFT JOIN orders o
                ON r.restaurant_id = o.restaurant_id
            GROUP BY r.restaurant_id, r.name
            ORDER BY total_revenue DESC
            """;

        try (
                Connection connection = DBConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                String restaurantName =
                        rs.getString("restaurant_name");

                double totalRevenue =
                        rs.getDouble("total_revenue");

                revenueMap.put(restaurantName, totalRevenue);
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error retrieving restaurant revenue", e
            );
        }

        return revenueMap;
    }


    @Override
    public void getCustomerOrderHistory(int customerId) {

        String sql = "{CALL GetCustomerOrderHistory(?)}";

        try (
                Connection connection = DBConnection.getConnection();
                CallableStatement cs = connection.prepareCall(sql)
        ) {

            cs.setInt(1, customerId);

            try (ResultSet rs = cs.executeQuery()) {

                while (rs.next()) {

                    System.out.println(
                            "Order ID: " + rs.getInt("order_id")
                                    + ", Customer: " + rs.getString("customer_name")
                                    + ", Restaurant: " + rs.getString("restaurant_name")
                                    + ", Amount: " + rs.getDouble("final_amount")
                                    + ", Date: " + rs.getTimestamp("ordertime")
                    );
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error executing customer order history procedure", e
            );
        }
    }

    @Override
    public void getRestaurantRevenueProcedure() {

        String sql = "{CALL GetRestaurantRevenue()}";

        try (
                Connection connection = DBConnection.getConnection();
                CallableStatement cs = connection.prepareCall(sql);
                ResultSet rs = cs.executeQuery()
        ) {

            while (rs.next()) {

                System.out.println(
                        "Restaurant: "
                                + rs.getString("restaurant_name")
                                + " | Revenue: "
                                + rs.getDouble("total_revenue")
                );
            }

        } catch (SQLException e) {
            throw new RuntimeException(
                    "Error executing restaurant revenue procedure", e
            );
        }
    }

    @Override
    public boolean placeOrder(
            int customerId,
            int restaurantId,
            int addressId,
            int foodItemId,
            int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be greater than zero"
            );
        }

        Connection connection = null;

        try {

            connection = DBConnection.getConnection();

            connection.setAutoCommit(false);

            // 1. Validate food item and obtain current price
            String priceSql = """
                SELECT food_price
                FROM food_item
                WHERE food_item_id = ?
                  AND restaurant_id = ?
                  AND availability = 'Available'
                """;

            BigDecimal itemPrice;

            try (PreparedStatement ps =
                         connection.prepareStatement(priceSql)) {

                ps.setInt(1, foodItemId);
                ps.setInt(2, restaurantId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Food item unavailable or invalid restaurant"
                        );
                    }

                    itemPrice = rs.getBigDecimal("food_price");
                }
            }

            // 2. Calculate order amount
            BigDecimal subtotal =
                    itemPrice.multiply(BigDecimal.valueOf(quantity));

            BigDecimal deliveryCharges = new BigDecimal("40.00");

            BigDecimal finalAmount =
                    subtotal.add(deliveryCharges);

            // 3. Insert order
            String orderSql = """
                INSERT INTO orders
                (customer_id, coupon_id, restaurant_id,
                 address_id, ordertime, sub_total,
                 delivery_charges, discount_amount, final_amount)
                VALUES (?, NULL, ?, ?, NOW(), ?, ?, 0, ?)
                """;

            int orderId;

            try (PreparedStatement ps =
                         connection.prepareStatement(
                                 orderSql,
                                 Statement.RETURN_GENERATED_KEYS
                         )) {

                ps.setInt(1, customerId);
                ps.setInt(2, restaurantId);
                ps.setInt(3, addressId);
                ps.setBigDecimal(4, subtotal);
                ps.setBigDecimal(5, deliveryCharges);
                ps.setBigDecimal(6, finalAmount);

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {

                    if (!rs.next()) {
                        throw new SQLException(
                                "Failed to generate order ID"
                        );
                    }

                    orderId = rs.getInt(1);
                }
            }

            // 4. Insert order item
            String itemSql = """
                INSERT INTO order_item
                (order_id, food_item_id, quantity, item_price)
                VALUES (?, ?, ?, ?)
                """;

            try (PreparedStatement ps =
                         connection.prepareStatement(itemSql)) {

                ps.setInt(1, orderId);
                ps.setInt(2, foodItemId);
                ps.setInt(3, quantity);
                ps.setBigDecimal(4, itemPrice);

                ps.executeUpdate();
            }

            // 5. Insert payment record
            String paymentSql = """
                INSERT INTO payment
                (order_id, reference_id, payment_amount,
                 payment_date, status, payment_type)
                VALUES (?, ?, ?, NOW(), 'PENDING', 'UPI')
                """;

            try (PreparedStatement ps =
                         connection.prepareStatement(paymentSql)) {

                ps.setInt(1, orderId);

                ps.setString(
                        2,
                        "TXN-" + UUID.randomUUID()
                );

                ps.setBigDecimal(3, finalAmount);

                ps.executeUpdate();
            }

            // 6. Commit
            connection.commit();

            System.out.println(
                    "Order placed successfully. Order ID: " + orderId
            );

            return true;

        } catch (SQLException e) {

            if (connection != null) {
                try {
                    connection.rollback();
                    System.out.println("Transaction rolled back");
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }
            }

            System.out.println(
                    "Order placement failed: " + e.getMessage()
            );

            return false;

        } finally {

            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    System.out.println(
                            "Error closing connection: " + e.getMessage()
                    );
                }
            }
        }
    }
}

