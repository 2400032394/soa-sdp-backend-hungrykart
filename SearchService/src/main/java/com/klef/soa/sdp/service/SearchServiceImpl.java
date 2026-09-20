package com.klef.soa.sdp.service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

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

        List<Restaurant> result = Arrays.stream(restaurants)
                .filter(r ->
                    r.getName().toLowerCase().contains(keyword.toLowerCase())
                    || r.getLocation().toLowerCase().contains(keyword.toLowerCase())
                )
                .collect(Collectors.toList());

        return result;
    }
}