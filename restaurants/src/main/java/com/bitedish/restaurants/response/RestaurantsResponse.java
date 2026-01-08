package com.bitedish.restaurants.response;

import com.bitedish.restaurants.model.Restaurant;
import lombok.Data;
import java.util.List;

@Data
public class RestaurantsResponse {
    private List<Restaurant> restaurant;
    private int totalPages;
    private int totalElements;
}