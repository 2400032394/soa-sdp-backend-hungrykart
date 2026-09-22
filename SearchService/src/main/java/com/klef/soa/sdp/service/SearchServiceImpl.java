package com.klef.soa.sdp.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.client.MenuClient;
import com.klef.soa.sdp.client.RestaurantClient;
import com.klef.soa.sdp.dto.MenuItem;
import com.klef.soa.sdp.dto.Restaurant;

@Service
public class SearchServiceImpl implements SearchService {

    @Autowired
    private RestaurantClient restaurantClient;

    @Autowired
    private MenuClient menuClient;

    @Override
    public List<Restaurant> search(String keyword) {

        List<Restaurant> restaurants =
                restaurantClient.getAllRestaurants();

        List<Restaurant> result = restaurants.stream()
                .filter(r ->
                    r.getName().toLowerCase().contains(keyword.toLowerCase())
                    || r.getLocation().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());

        return result;
    }

    @Override
    public List<MenuItem> searchMenu(String keyword) {

        List<MenuItem> menuItems =
                menuClient.getAllMenuItems();

        return menuItems.stream()
                .filter(m ->
                    (m.getName() != null &&
                     m.getName().toLowerCase()
                      .contains(keyword.toLowerCase()))
                    ||
                    (m.getCategory() != null &&
                     m.getCategory().toLowerCase()
                      .contains(keyword.toLowerCase()))
                )
                .collect(Collectors.toList());
    }
}