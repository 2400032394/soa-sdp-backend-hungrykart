
package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Restaurant;

public interface RestaurantService {

    // CREATE
    Restaurant addRestaurant(Restaurant restaurant);

    // READ BY ID
    Restaurant getRestaurantById(Long id);

    // READ ALL
    List<Restaurant> getAllRestaurants();

    // UPDATE
    Restaurant updateRestaurant(Long id, Restaurant restaurant);

    // DELETE
    void deleteRestaurant(Long id);
}
