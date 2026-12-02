package com.jdbc.service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.jdbc.dao.CustomerDAO;
import com.jdbc.dao.MenuItemDAO;
import com.jdbc.dao.OrderDAO;
import com.jdbc.exception.RecordNotFoundException;
import com.jdbc.exception.ServiceException;
import com.jdbc.exception.ValidationException;
import com.jdbc.model.MenuItem;
import com.jdbc.model.NewOrder;
import com.jdbc.model.OrderItem;
import com.jdbc.model.Views.OrderDetail;
import com.jdbc.model.Views.RollbackResult;
import com.jdbc.util.TransactionManager;

public class OrderService {

	/**
	 * Flat delivery fee calculated by the application (the schema says "the app
	 * calculates it").
	 */
	public static final BigDecimal DELIVERY_CHARGE = new BigDecimal("30.00");

	private final OrderDAO orderDao = new OrderDAO();
	private final MenuItemDAO menuDao = new MenuItemDAO();
	private final CustomerDAO customerDao = new CustomerDAO();

	/**
	 * TRANSACTION: orders + order_item (batch) + order_status_history are saved
	 * together. If any step fails everything is rolled back.
	 *
	 * @param cart item_id -> quantity
	 * @return new order id
	 */
	public int placeOrder(int customerId, int addressId, int restaurantId, Map<Integer, Integer> cart) {
		if (cart.isEmpty()) {
			throw new ValidationException("An order must contain at least one item.");
		}
		return TransactionManager.inTransaction(c -> {
			customerDao.findById(c, customerId)
					.orElseThrow(() -> new RecordNotFoundException("No customer found with id " + customerId));
			if (!orderDao.addressBelongsToCustomer(c, addressId, customerId)) {
				throw new ValidationException(
						"Address " + addressId + " does not belong to customer " + customerId + ".");
			}

			List<OrderItem> lines = new ArrayList<>();
			BigDecimal subtotal = BigDecimal.ZERO;
			for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
				int itemId = entry.getKey();
				int qty = entry.getValue();
				if (qty <= 0) {
					throw new ValidationException("Quantity must be greater than 0 (item " + itemId + ").");
				}
				MenuItem m = menuDao.findById(c, itemId, false)
						.orElseThrow(() -> new RecordNotFoundException("No menu item found with id " + itemId));
				if (m.getRestaurantId() != restaurantId) {
					throw new ValidationException(
							"Item " + itemId + " does not belong to restaurant " + restaurantId + ".");
				}
				if (!m.isAvailable()) {
					throw new ValidationException("Item '" + m.getName() + "' is currently unavailable.");
				}
				lines.add(new OrderItem(m.getItemId(), m.getName(), m.getPrice(), qty));
				subtotal = subtotal.add(m.getPrice().multiply(BigDecimal.valueOf(qty)));
			}

			NewOrder order = new NewOrder(customerId, restaurantId, addressId, subtotal, DELIVERY_CHARGE,
					BigDecimal.ZERO);
			int orderId = orderDao.insertOrder(c, order);
			orderDao.insertOrderItems(c, orderId, lines);
			orderDao.insertStatusHistory(c, orderId, "PLACED", "Order placed from JDBC console application");
			return orderId;
		});
	}

	public OrderDetail getDetail(int orderId) {
		return TransactionManager.execute(c -> orderDao.findDetail(c, orderId)
				.orElseThrow(() -> new RecordNotFoundException("No order found with id " + orderId)));
	}

	/**
	 * TRANSACTION DEMONSTRATION: inserts a valid order header + a valid line, then
	 * a line that references a non-existent item. MySQL rejects it (foreign key),
	 * the whole transaction is rolled back, and the order count is unchanged.
	 */
	public RollbackResult demonstrateRollback(int customerId, int addressId, int restaurantId, int validItemId) {
		int before = TransactionManager.execute(orderDao::countOrders);
		String failure = null;
		try {
			TransactionManager.inTransaction(c -> {
				MenuItem item = menuDao.findById(c, validItemId, false)
						.orElseThrow(() -> new RecordNotFoundException("No menu item found with id " + validItemId));
				NewOrder header = new NewOrder(customerId, restaurantId, addressId, item.getPrice(), DELIVERY_CHARGE,
						BigDecimal.ZERO);
				int orderId = orderDao.insertOrder(c, header);
				orderDao.insertOrderItems(c, orderId,
						List.of(new OrderItem(item.getItemId(), item.getName(), item.getPrice(), 1)));
				System.out.println("  Step 1-2 done (order " + orderId + " + valid line inserted, NOT yet committed).");
				// Deliberate failure: item_id -999 does not exist -> foreign key violation
				orderDao.insertOrderItems(c, orderId, List.of(new OrderItem(-999, "Ghost item", item.getPrice(), 1)));
				return orderId;
			});
		} catch (ServiceException e) {
			failure = e.getMessage();
		}
		int after = TransactionManager.execute(orderDao::countOrders);
		return new RollbackResult(before, after, failure);
	}
}
