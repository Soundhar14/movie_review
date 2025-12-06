package com.interview.movieReview.movie.dto;

import lombok.*;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MovieResponse {

    private Long id;
    private String title;
    private String genre;
    private String releaseDate;
    private String description;
    private String director;

    private List<ReviewDto> reviews;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class ReviewDto {
        private Long id;
        private String userName;
        private String content;
        private int rating;
    }
}
