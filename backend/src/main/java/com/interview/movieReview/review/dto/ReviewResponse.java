package com.interview.movieReview.review.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class ReviewResponse {

    private Long id;
    private Movie movie;
    private User user;
    private String content;
    private int rating;

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Builder
    public static class Movie {
        private Long id;
        private String title;
    }

    @Data
    @AllArgsConstructor 
    @NoArgsConstructor
    @Builder
    public static class User {
        private Long id;
        private String userName;
    }
    
}
