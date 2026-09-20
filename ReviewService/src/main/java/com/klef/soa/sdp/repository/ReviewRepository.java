package com.klef.soa.sdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.soa.sdp.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long> {

}