package com.bitedish.restaurants.service;

import com.bitedish.restaurants.dao.RestaurantDAO;
import org.springframework.stereotype.Service;

@Service
public class MenuService {

    RestaurantDAO restaurantDAO;

    public MenuService(RestaurantDAO restaurantDAO) {
        this.restaurantDAO = restaurantDAO;
    }

    private String createMenu(){
        return "";
    }

    private String updateMenu(){
        return null;
    }
}
