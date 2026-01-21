package com.bitedish.restaurants.service;

import com.bitedish.restaurants.dao.RestaurantDAO;
import com.bitedish.restaurants.entity.RestaurantEntity;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Slf4j
public class RestaurantService {
    private RestaurantDAO restaurantDAO;

    @Autowired
    private KafkaProducerService kafkaProducerService;
    public RestaurantService(RestaurantDAO restaurantDAO) {
        this.restaurantDAO = restaurantDAO;
    }

    public List<RestaurantEntity> getAllRestaurants() throws Exception {
        try {
            return restaurantDAO.findAll();
        }catch (Exception ex){
            log.error("Error while fetching restaurants from db");
            throw ex;
        }
    }

    public RestaurantEntity getRestaurant(UUID uuid) throws Exception {
        try {
            Optional<RestaurantEntity> restaurantEntity = restaurantDAO.findById(uuid);
            kafkaProducerService.sendMessageWithCallback("bite-topic", restaurantEntity.get());
            return ResponseEntity.ok(restaurantEntity.get()).getBody();
        }catch (Exception ex){
            log.error("Error while fetching restaurants from db");
            throw ex;
        }
    }

}
