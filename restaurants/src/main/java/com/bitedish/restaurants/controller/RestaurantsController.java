package com.bitedish.restaurants.controller;

import com.bitedish.restaurants.entity.RestaurantEntity;
import com.bitedish.restaurants.service.MenuService;
import com.bitedish.restaurants.service.RestaurantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/restaurants")
public class RestaurantsController {

    private RestaurantService restaurantService;
    private MenuService menuService;

    public RestaurantsController(RestaurantService restaurantService, MenuService menuService) {
        this.restaurantService = restaurantService;
        this.menuService = menuService;
    }

    @GetMapping
    public ResponseEntity<List<RestaurantEntity>> getAllRestaurant(){
        try{
            log.info("Fetching all restaurants");
            return ResponseEntity.ok(restaurantService.getAllRestaurants());
        }
        catch (Exception ex){
            log.error("Something wrong while fetching restaurants",ex);
            return new ResponseEntity("Something wrong while fetching restaurants",HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/{restaurantId}")
    public ResponseEntity getRestaurant(@PathVariable UUID restaurantId) {
        try {
            log.info("Fetching restaurant by ID");
            return ResponseEntity.ok(restaurantService.getRestaurant(restaurantId));
        } catch (Exception e) {
            log.error("Something wrong while fetching a restaurant", e);
            return new ResponseEntity("Something wrong while fetching a restaurant", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

}