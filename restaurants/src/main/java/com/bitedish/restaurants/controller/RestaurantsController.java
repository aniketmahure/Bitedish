package com.bitedish.restaurants.controller;

import com.bitedish.restaurants.model.Menu;
import com.bitedish.restaurants.model.Restaurant;
import com.bitedish.restaurants.response.RestaurantsResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/restaurants")
public class RestaurantsController {

    @GetMapping("/")
    public RestaurantsResponse getAllRestaurant(){
        return null;
    }

    @GetMapping("/{restaurantId}")
    public Restaurant getRestaurant(){
        return null;
    }

    @GetMapping("/{restaurantId}/menu")
    public Restaurant getRestaurantMenu(){
        return null;
    }

    @PostMapping("/")
    public Restaurant createRestaurant(){
        return null;
    }

    @PostMapping("{restaurantId}/menu")
    public Menu createMenu(){
        return null;
    }

    @PutMapping("{restaurantId}/menu/{itemId}/availability")
    public String updateMenu(){
        return null;
    }

}