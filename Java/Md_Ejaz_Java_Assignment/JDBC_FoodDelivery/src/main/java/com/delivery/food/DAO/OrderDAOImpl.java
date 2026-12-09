package com.delivery.food.DAO;

import com.delivery.food.Model.Order;
import com.delivery.food.Model.OrderItem;
import com.delivery.food.Model.RestaurantReport;
import com.delivery.food.Util.ConnectionUtil;
import com.delivery.food.Model.OrderDetails;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public List<OrderDetails> getOrderDetails()
            throws SQLException {

        String sql = """
                SELECT
                    o.order_id,
                    CONCAT(c.first_name, ' ', c.last_name) AS customer_name,
                    c.email AS customer_email,
                    r.restaurant_name,
                    o.total_amount,
                    o.order_status,
                    o.order_date
                FROM orders o
                JOIN customers c
                    ON o.customer_id = c.customer_id
                JOIN restaurants r
                    ON o.restaurant_id = r.restaurant_id
                ORDER BY o.order_id
                """;

        List<OrderDetails> orderDetailsList =
                new ArrayList<>();

        try (
                Connection con =
                        ConnectionUtil.createConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                OrderDetails orderDetails =
                        new OrderDetails();

                orderDetails.setOrderId(
                        rs.getInt("order_id")
                );

                orderDetails.setCustomerName(
                        rs.getString("customer_name")
                );

                orderDetails.setCustomerEmail(
                        rs.getString("customer_email")
                );

                orderDetails.setRestaurantName(
                        rs.getString("restaurant_name")
                );

                orderDetails.setTotalAmount(
                        rs.getBigDecimal("total_amount")
                );

                orderDetails.setOrderStatus(
                        rs.getString("order_status")
                );

                Timestamp timestamp =
                        rs.getTimestamp("order_date");

                if (timestamp != null) {
                    orderDetails.setOrderDate(
                            timestamp.toLocalDateTime()
                    );
                }

                orderDetailsList.add(orderDetails);
            }
        }

        return orderDetailsList;
    }

    @Override
    public List<RestaurantReport> getRestaurantReport()
            throws SQLException {

        String sql = """
            SELECT
                r.restaurant_id,
                r.restaurant_name,
                COUNT(o.order_id) AS total_orders,
                COALESCE(SUM(o.total_amount), 0) AS total_revenue
            FROM restaurants r
            LEFT JOIN orders o
                ON r.restaurant_id = o.restaurant_id
            GROUP BY
                r.restaurant_id,
                r.restaurant_name
            ORDER BY total_revenue DESC
            """;

        List<RestaurantReport> reports = new ArrayList<>();

        try (
                Connection con =
                        ConnectionUtil.createConnection();

                PreparedStatement ps =
                        con.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()
        ) {

            while (rs.next()) {

                RestaurantReport report =
                        new RestaurantReport();

                report.setRestaurantId(
                        rs.getInt("restaurant_id")
                );

                report.setRestaurantName(
                        rs.getString("restaurant_name")
                );

                report.setTotalOrders(
                        rs.getInt("total_orders")
                );

                report.setTotalRevenue(
                        rs.getBigDecimal("total_revenue")
                );

                reports.add(report);
            }
        }
        return reports;
    }

    @Override
    public List<OrderDetails> getCustomerOrders(int customerId)
            throws SQLException {

        String sql = "{CALL get_customer_orders(?)}";

        List<OrderDetails> orders = new ArrayList<>();

        try (
                Connection con = ConnectionUtil.createConnection();
                CallableStatement cs = con.prepareCall(sql)
        ) {

            cs.setInt(1, customerId);

            try (ResultSet rs = cs.executeQuery()) {

                while (rs.next()) {

                    OrderDetails details = new OrderDetails();

                    details.setOrderId(
                            rs.getInt("order_id")
                    );

                    details.setCustomerName(
                            rs.getString("customer_name")
                    );

                    details.setCustomerEmail(
                            rs.getString("customer_email")
                    );

                    details.setRestaurantName(
                            rs.getString("restaurant_name")
                    );

                    details.setTotalAmount(
                            rs.getBigDecimal("total_amount")
                    );

                    details.setOrderStatus(
                            rs.getString("order_status")
                    );

                    Timestamp timestamp =
                            rs.getTimestamp("order_date");

                    if (timestamp != null) {
                        details.setOrderDate(
                                timestamp.toLocalDateTime()
                        );
                    }

                    orders.add(details);
                }
            }
        }

        return orders;
    }

    @Override
    public RestaurantReport getRestaurantRevenue(int restaurantId)
            throws SQLException {

        String sql = "{CALL get_restaurant_revenue(?)}";

        try (
                Connection con = ConnectionUtil.createConnection();
                CallableStatement cs = con.prepareCall(sql)
        ) {

            cs.setInt(1, restaurantId);

            try (ResultSet rs = cs.executeQuery()) {

                if (rs.next()) {

                    RestaurantReport report =
                            new RestaurantReport();

                    report.setRestaurantId(
                            rs.getInt("restaurant_id")
                    );

                    report.setRestaurantName(
                            rs.getString("restaurant_name")
                    );

                    report.setTotalOrders(
                            rs.getInt("total_orders")
                    );

                    report.setTotalRevenue(
                            rs.getBigDecimal("total_revenue")
                    );

                    return report;
                }
            }
        }

        return null;
    }

    @Override
    public boolean placeOrder(Order order,
                              List<OrderItem> orderItems)
            throws SQLException {

        String orderSql = """
            INSERT INTO orders
            (
                customer_id,
                restaurant_id,
                delivery_address_line1,
                delivery_address_line2,
                delivery_city,
                delivery_state,
                delivery_pincode,
                subtotal,
                delivery_charge,
                discount_amount,
                total_amount,
                order_status
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
            """;

        String itemSql = """
            INSERT INTO order_items
            (
                order_id,
                menu_item_id,
                food_name_snapshot,
                quantity,
                price_at_order,
                item_total
            )
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        Connection con = null;

        try {

            con = ConnectionUtil.createConnection();

            // Begin transaction
            con.setAutoCommit(false);

            int orderId;

            // STEP 1: Insert order
            try (PreparedStatement orderPs =
                         con.prepareStatement(
                                 orderSql,
                                 Statement.RETURN_GENERATED_KEYS
                         )) {

                orderPs.setInt(1, order.getCustomerId());
                orderPs.setInt(2, order.getRestaurantId());

                orderPs.setString(
                        3,
                        order.getDeliveryAddressLine1()
                );

                orderPs.setString(
                        4,
                        order.getDeliveryAddressLine2()
                );

                orderPs.setString(
                        5,
                        order.getDeliveryCity()
                );

                orderPs.setString(
                        6,
                        order.getDeliveryState()
                );

                orderPs.setString(
                        7,
                        order.getDeliveryPincode()
                );

                orderPs.setBigDecimal(
                        8,
                        order.getSubtotal()
                );

                orderPs.setBigDecimal(
                        9,
                        order.getDeliveryCharge()
                );

                orderPs.setBigDecimal(
                        10,
                        order.getDiscountAmount()
                );

                orderPs.setBigDecimal(
                        11,
                        order.getTotalAmount()
                );

                orderPs.setString(
                        12,
                        order.getOrderStatus()
                );

                int rowsAffected =
                        orderPs.executeUpdate();

                if (rowsAffected == 0) {
                    throw new SQLException(
                            "Order could not be created"
                    );
                }

                // Get auto-generated order_id
                try (ResultSet generatedKeys =
                             orderPs.getGeneratedKeys()) {

                    if (generatedKeys.next()) {

                        orderId =
                                generatedKeys.getInt(1);

                    } else {

                        throw new SQLException(
                                "Order created but order ID was not generated"
                        );
                    }
                }
            }

            // STEP 2: Insert order items
            try (PreparedStatement itemPs =
                         con.prepareStatement(itemSql)) {

                for (OrderItem item : orderItems) {

                    itemPs.setInt(1, orderId);

                    itemPs.setInt(
                            2,
                            item.getMenuItemId()
                    );

                    itemPs.setString(
                            3,
                            item.getFoodNameSnapshot()
                    );

                    itemPs.setInt(
                            4,
                            item.getQuantity()
                    );

                    itemPs.setBigDecimal(
                            5,
                            item.getPriceAtOrder()
                    );

                    itemPs.setBigDecimal(
                            6,
                            item.getItemTotal()
                    );

                    itemPs.executeUpdate();
                }
            }

            // Everything successful
            con.commit();

            order.setOrderId(orderId);

            return true;

        } catch (SQLException e) {

            if (con != null) {
                try {
                    con.rollback();
                } catch (SQLException rollbackException) {
                    e.addSuppressed(rollbackException);
                }
            }
            throw e;
        } finally {
            if (con != null) {

                try {
                    con.setAutoCommit(true);
                } catch (SQLException ignored) {
                }

                try {
                    con.close();
                } catch (SQLException ignored) {
                }
            }
        }
    }

}
