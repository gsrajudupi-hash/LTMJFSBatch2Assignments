package com.jdbc.service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Map;

import com.jdbc.dao.MenuItemDAO;
import com.jdbc.dao.RestaurantDAO;
import com.jdbc.exception.RecordNotFoundException;
import com.jdbc.exception.ValidationException;
import com.jdbc.model.MenuItem;
import com.jdbc.model.Views.MenuItemView;
import com.jdbc.model.Views.RestaurantRow;
import com.jdbc.util.TransactionManager;

public class MenuService {

	private final MenuItemDAO menuDao = new MenuItemDAO();
	private final RestaurantDAO restaurantDao = new RestaurantDAO();

	public List<RestaurantRow> listRestaurants() {
		return TransactionManager.execute(restaurantDao::findAll);
	}

	public Map<Integer, String> listCategories() {
		return TransactionManager.execute(restaurantDao::findAllCategories);
	}

	public List<MenuItemView> viewMenu(int restaurantId) {
		return TransactionManager.execute(c -> {
			if (!restaurantDao.exists(c, restaurantId)) {
				throw new RecordNotFoundException("No restaurant found with id " + restaurantId);
			}
			return menuDao.findByRestaurant(c, restaurantId);
		});
	}

	public List<MenuItemView> search(String keyword, BigDecimal min, BigDecimal max) {
		if (min.compareTo(max) > 0) {
			throw new ValidationException("Minimum price cannot be greater than maximum price.");
		}
		return TransactionManager.execute(c -> menuDao.search(c, keyword, min, max));
	}

	public int addItem(MenuItem item) {
		validateItem(item);
		return TransactionManager.execute(c -> menuDao.insert(c, item));
	}

	/**
	 * BATCH: all rows are inserted in ONE transaction - either all succeed or none.
	 */
	public int addItemsBatch(List<MenuItem> items) {
		if (items.isEmpty()) {
			throw new ValidationException("Nothing to insert.");
		}
		items.forEach(this::validateItem);
		return TransactionManager.inTransaction(c -> menuDao.batchInsert(c, items));
	}

	/**
	 * TRANSACTION: update price + write price history atomically. The row is locked
	 * with SELECT ... FOR UPDATE so the "old price" we record is the real one.
	 * 
	 * @return the old price
	 */
	public BigDecimal updatePrice(int itemId, BigDecimal newPrice) {
		if (newPrice.signum() <= 0) {
			throw new ValidationException("Price must be greater than 0.");
		}
		BigDecimal scaled = newPrice.setScale(2, RoundingMode.HALF_UP);
		return TransactionManager.inTransaction(c -> {
			MenuItem item = menuDao.findById(c, itemId, true)
					.orElseThrow(() -> new RecordNotFoundException("No menu item found with id " + itemId));
			BigDecimal oldPrice = item.getPrice();
			if (oldPrice.compareTo(scaled) == 0) {
				throw new ValidationException("New price is the same as the current price.");
			}
			menuDao.updatePrice(c, itemId, scaled);
			menuDao.insertPriceHistory(c, itemId, oldPrice, scaled);
			return oldPrice;
		});
	}

	private void validateItem(MenuItem m) {
		if (m.getName() == null || m.getName().isBlank()) {
			throw new ValidationException("Item name is required.");
		}
		if (m.getPrice() == null || m.getPrice().signum() <= 0) {
			throw new ValidationException("Price must be greater than 0.");
		}
		m.setPrice(m.getPrice().setScale(2, RoundingMode.HALF_UP));
	}
}
