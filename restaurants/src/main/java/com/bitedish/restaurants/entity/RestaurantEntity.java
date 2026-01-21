package com.bitedish.restaurants.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.UUID;

@Data
@Entity
@Table(name = "restaurants")
public class RestaurantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;
    private String description;
    private String address;
    private String city;
    private String zipcode;
    private String phone;
    private String email;
    private String cuisine;
    private BigDecimal rating;
    private Integer totalReviews;
    private BigDecimal minimumOrder;
    private BigDecimal deliveryFee;
    private String estimatedDeliveryTime;
    private Boolean isOpen;
    private Boolean isActive;
    private UUID ownerId;
    private String imageUrl;
    private BigDecimal latitude;
    private BigDecimal longitude;
    private Timestamp createdAt;
    private Timestamp updatedAt;
}
