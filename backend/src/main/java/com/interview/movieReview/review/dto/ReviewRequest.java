package com.interview.movieReview.review.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class ReviewRequest {
    
    private Long movieId;
    private Long userId;
    private String content;
    private int rating;
    
}
