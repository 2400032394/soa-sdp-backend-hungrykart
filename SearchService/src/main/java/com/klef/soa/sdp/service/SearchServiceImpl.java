package com.klef.soa.sdp.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.klef.soa.sdp.dto.MenuItem;
import com.klef.soa.sdp.dto.Restaurant;

@Service
public class SearchServiceImpl implements SearchService {

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public List<Restaurant> search(String keyword) {

        Restaurant[] restaurants = restTemplate.getForObject(
                "http://RestaurantService/restaurants",
                Restaurant[].class
        );

        return Arrays.stream(restaurants)
                .filter(r ->
                    r.getName() != null &&
                    r.getName().toLowerCase().contains(keyword.toLowerCase())
                    ||
                    r.getLocation() != null &&
                    r.getLocation().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());
    }

    @Override
    public List<MenuItem> searchMenu(String keyword) {

        MenuItem[] menuItems = restTemplate.getForObject(
                "http://MenuService/menu",
                MenuItem[].class
        );

        System.out.println("Menu items received: "
                + Arrays.toString(menuItems));

        System.out.println("Keyword: " + keyword);

        return Arrays.stream(menuItems)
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