USE fooddeliverydb;

SHOW PROCEDURE STATUS
WHERE db = 'fooddeliverydb';

DELIMITER $$

-- 1) IN parameters only: change an order's status and log it, atomically.
DROP PROCEDURE IF EXISTS update_order_status$$
CREATE PROCEDURE update_order_status(
    IN p_order_id   INT,
    IN p_new_status VARCHAR(30),
    IN p_notes      VARCHAR(255)
)
BEGIN
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        RESIGNAL;
    END;

    IF NOT EXISTS (SELECT 1 FROM orders WHERE order_id = p_order_id) THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Order not found';
    END IF;

    START TRANSACTION;
        UPDATE orders SET status = p_new_status WHERE order_id = p_order_id;
        INSERT INTO order_status_history (order_id, status, notes)
        VALUES (p_order_id, p_new_status, p_notes);
    COMMIT;
END$$

-- 2) IN + OUT parameters: order count and total spent for a customer.
DROP PROCEDURE IF EXISTS customer_order_summary$$
CREATE PROCEDURE customer_order_summary(
    IN  p_customer_id  INT,
    OUT p_total_orders INT,
    OUT p_total_spent  DECIMAL(12,2)
)
BEGIN
    IF NOT EXISTS (SELECT 1 FROM customer WHERE customer_id = p_customer_id) THEN
        SIGNAL SQLSTATE '45000' SET MESSAGE_TEXT = 'Customer not found';
    END IF;

    SELECT COUNT(*), COALESCE(SUM(total_amount), 0)
      INTO p_total_orders, p_total_spent
      FROM orders
     WHERE customer_id = p_customer_id
       AND status <> 'CANCELLED';
END$$

-- 3) Returns a result set: all orders in a given status (JOINs).
DROP PROCEDURE IF EXISTS orders_by_status$$
CREATE PROCEDURE orders_by_status(IN p_status VARCHAR(30))
BEGIN
    SELECT o.order_id,
           c.full_name AS customer,
           r.name      AS restaurant,
           o.total_amount,
           o.order_datetime
      FROM orders o
      JOIN customer   c ON c.customer_id   = o.customer_id
      JOIN restaurant r ON r.restaurant_id = o.restaurant_id
     WHERE o.status = p_status
     ORDER BY o.order_datetime DESC;
END$$

DELIMITER ;