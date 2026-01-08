package com.bitedish.restaurants.dao;

import com.bitedish.restaurants.entity.RestaurantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

@Repository
public interface RestaurantDAO extends JpaRepository<RestaurantEntity, UUID>{

}
