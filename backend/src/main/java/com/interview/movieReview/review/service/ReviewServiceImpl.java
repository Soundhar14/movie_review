package com.interview.movieReview.review.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.interview.movieReview.movie.Movie;
import com.interview.movieReview.movie.MovieRepository;
import com.interview.movieReview.review.Review;
import com.interview.movieReview.review.ReviewRepository;
import com.interview.movieReview.review.dto.ReviewRequest;
import com.interview.movieReview.review.dto.ReviewResponse;
import com.interview.movieReview.user.entity.User;
import com.interview.movieReview.user.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final MovieRepository movieRepository;
    private final UserRepository userRepository;

    @Override
    public ReviewResponse saveReview(ReviewRequest reviewRequest) {

        Movie movie = movieRepository.findById(reviewRequest.getMovieId())
                .orElseThrow(() -> new RuntimeException("Movie not found with id: " + reviewRequest.getMovieId()));

        User user = userRepository.findById(reviewRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + reviewRequest.getUserId()));

        Review review = Review.builder()
                .movie(movie)
                .user(user)
                .content(reviewRequest.getContent())
                .rating(reviewRequest.getRating())
                .build();

        Review savedReview = reviewRepository.save(review);

        return toResponseDto(savedReview);
    }

    @Override
    public ReviewResponse getReviewById(Long id) {
        Optional<Review> reviewOpt = reviewRepository.findById(id);
        return reviewOpt.map(this::toResponseDto).orElse(null);
    }

    @Override
    public List<ReviewResponse> getAllReviews() {
        return reviewRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteReview(Long id) {
        reviewRepository.deleteById(id);
    }

    private ReviewResponse toResponseDto(Review review) {
        return ReviewResponse.builder()
                .id(review.getId())
                .content(review.getContent())
                .rating(review.getRating())
                .movie(ReviewResponse.Movie.builder()
                        .id(review.getMovie().getId())
                        .title(review.getMovie().getTitle())
                        .build())
                .user(ReviewResponse.User.builder()
                        .id(review.getUser().getId())
                        .userName(review.getUser().getUsername())
                        .build())
                .build();
    }
}
