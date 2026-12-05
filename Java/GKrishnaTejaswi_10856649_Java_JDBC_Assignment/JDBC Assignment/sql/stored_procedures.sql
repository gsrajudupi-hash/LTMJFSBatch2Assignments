USE ofdms;
DELIMITER //
CREATE PROCEDURE get_customer_orders(IN p_customer_id INT)
BEGIN
   SELECT order_id, status, final_amount, order_datetime
   FROM Orders
   WHERE customer_id = p_customer_id
   ORDER BY order_datetime DESC;
END //
CREATE PROCEDURE update_order_status(IN p_order_id INT, IN p_status VARCHAR(30))
BEGIN
   UPDATE Orders SET status = p_status WHERE order_id = p_order_id;
   INSERT INTO Order_Status_History (order_id, status, remarks)
   VALUES (p_order_id, p_status, 'Updated via Stored Procedure');
END //
DELIMITER ;