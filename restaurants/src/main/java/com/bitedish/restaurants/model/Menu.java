package com.bitedish.restaurants.model;

import lombok.Data;
import java.util.List;

@Data
public class Menu {
    private String id;
    private String name;
    private List<Item> items;
}