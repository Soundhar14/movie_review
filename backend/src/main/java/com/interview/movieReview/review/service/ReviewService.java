package com.interview.movieReview.review.service;

import java.util.List;

import com.interview.movieReview.review.dto.ReviewRequest;
import com.interview.movieReview.review.dto.ReviewResponse;

public interface ReviewService {

    ReviewResponse saveReview(ReviewRequest reviewRequest);

    ReviewResponse getReviewById(Long id);

    List<ReviewResponse> getAllReviews();

    void deleteReview(Long id);
}
