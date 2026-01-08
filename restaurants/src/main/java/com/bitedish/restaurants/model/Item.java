package com.bitedish.restaurants.model;

import lombok.Data;

@Data
public class Item {
    private String id;
    private String name;
    private String description;
    private double prices;
    private String imgUrl;
    private boolean isVeg;
    private boolean isAvailable;
    private int preparationTime;
}