package com.bitedish.restaurants.model;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Restaurant {

    @NotBlank(message = "Id is required")
    private String id;

    @NotBlank(message = "Restaurant name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
    private String name;

    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;

    @NotBlank(message = "Address is required")
    @Size(max = 255, message = "Address cannot exceed 255 characters")
    private String address;

    @NotNull(message = "Phone number is required")
    @Digits(integer = 10, fraction = 0, message = "Phone number must be 10 digits")
    private Integer phone;

    @NotBlank(message = "City is required")
    private String city;

    @DecimalMin(value = "0.0", message = "Rating cannot be less than 0")
    @DecimalMax(value = "5.0", message = "Rating cannot be more than 5")
    private double rating;

    @NotBlank(message = "Cuisine is required")
    private String cuisine;

    @NotBlank(message = "Delivery time is required")
    private String deliveryTime;

    @NotBlank(message = "Minimum order is required")
    private String minimumOrder;

    private boolean isOpen;

    @NotBlank(message = "Image URL is required")
    @Pattern(
            regexp = "^(http|https)://.*$",
            message = "Image URL must be a valid HTTP or HTTPS URL"
    )
    private String imgUrl;
    private String status;
}