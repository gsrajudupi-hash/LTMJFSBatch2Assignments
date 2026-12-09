package com.ofdms.service;

import com.ofdms.dao.RestaurantDAO;

import com.ofdms.model.Restaurant;

import java.util.List;

public class RestaurantService {

    private final RestaurantDAO restaurantDAO = new RestaurantDAO();

    public List<Restaurant> getAllActiveRestaurants() {

        return restaurantDAO.getAllActiveRestaurants();

    }

    public void showRestaurantWithMenuCount() {

        restaurantDAO.showRestaurantWithMenuCount();

    }

    public void showRestaurantSales() {

        restaurantDAO.showRestaurantSales();

    }

}
 