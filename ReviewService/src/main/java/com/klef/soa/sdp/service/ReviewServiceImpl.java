package com.klef.soa.sdp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.soa.sdp.entity.Review;
import com.klef.soa.sdp.repository.ReviewRepository;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Override
    public Review addReview(Review review) {
        return reviewRepository.save(review);
    }

    @Override
    public Review getReviewById(Long id) {
        return reviewRepository.findById(id).orElse(null);
    }

    @Override
    public List<Review> getAllReviews() {
        return reviewRepository.findAll();
    }

    @Override
    public Review updateReview(Long id, Review review) {

        Review existingReview =
                reviewRepository.findById(id).orElse(null);

        if (existingReview != null) {

            existingReview.setRestaurantId(review.getRestaurantId());
            existingReview.setUserId(review.getUserId());
            existingReview.setRating(review.getRating());
            existingReview.setComment(review.getComment());

            return reviewRepository.save(existingReview);
        }

        return null;
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }
}