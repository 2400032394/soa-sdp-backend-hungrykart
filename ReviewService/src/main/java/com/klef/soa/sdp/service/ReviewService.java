package com.klef.soa.sdp.service;

import java.util.List;

import com.klef.soa.sdp.entity.Review;

public interface ReviewService {

    Review addReview(Review review);

    Review getReviewById(Long id);

    List<Review> getAllReviews();

    Review updateReview(Long id, Review review);

    void deleteReview(Long id);
}