package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.soa.sdp.entity.Restaurant;

public interface RestaurantRepository extends JpaRepository<Restaurant, Long> {

}