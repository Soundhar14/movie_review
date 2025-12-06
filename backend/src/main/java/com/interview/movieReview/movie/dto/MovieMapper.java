package com.interview.movieReview.movie.dto;

import com.interview.movieReview.movie.Movie;
import com.interview.movieReview.review.Review;
import com.interview.movieReview.review.dto.ReviewRequest;
import com.interview.movieReview.user.entity.User; 


import java.util.List;
import java.util.stream.Collectors;

public class MovieMapper {

    public static MovieResponse toDto(Movie movie) {
        if (movie == null) return null;

        List<MovieResponse.ReviewDto> reviewDtos = null;
        if (movie.getReviews() != null && !movie.getReviews().isEmpty()) {
            reviewDtos = movie.getReviews().stream()
                    .map(r -> MovieResponse.ReviewDto.builder()
                            .id(r.getId())
                            .userName(r.getUser().getUsername())
                            .content(r.getContent())
                            .rating(r.getRating())
                            .build())
                    .collect(Collectors.toList());
        }

        return MovieResponse.builder()
                .id(movie.getId())
                .title(movie.getTitle())
                .genre(movie.getGenre())
                .releaseDate(movie.getReleaseDate() != null ? movie.getReleaseDate().toString() : null)
                .description(movie.getDescription())
                .director(movie.getDirector())
                .reviews(reviewDtos)
                .build();
    }
    
    public static Review toEntity(ReviewRequest dto, Movie movie, User user) {
        if (dto == null || movie == null || user == null) return null;

        return Review.builder()
                .movie(movie)
                .user(user)
                .content(dto.getContent())
                .rating(dto.getRating())
                .build();
    }
    
}
