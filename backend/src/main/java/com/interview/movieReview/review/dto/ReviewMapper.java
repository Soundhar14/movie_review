package com.interview.movieReview.review.dto;


import com.interview.movieReview.movie.Movie;
import com.interview.movieReview.review.Review;
import com.interview.movieReview.user.entity.User;

public class ReviewMapper {

    public static Review toEntity(ReviewRequest dto, Movie movie, User user) {
        if (dto == null || movie == null || user == null) return null;

        return Review.builder()
                .movie(movie)
                .user(user)
                .content(dto.getContent())
                .rating(dto.getRating())
                .build();
    }

    
    public static ReviewResponse toDto(Review review) {
        if (review == null) return null;

        ReviewResponse.Movie movieDto = ReviewResponse.Movie.builder()
                .id(review.getMovie().getId())
                .title(review.getMovie().getTitle())
                .build();

        ReviewResponse.User userDto = ReviewResponse.User.builder()
                .id(review.getUser().getId())
                .userName(review.getUser().getUsername())
                .build();

        return ReviewResponse.builder()
                .id(review.getId())
                .movie(movieDto)
                .user(userDto)
                .content(review.getContent())
                .rating(review.getRating())
                .build();
    }
}
