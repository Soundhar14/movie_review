package com.interview.movieReview.movie.dto;

import java.util.List;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class MovieRequest {

    private String title;
    private String genre;
    private String releaseDate; 
    private String description;
    private String director;
    
    private List<Long> reviewIds;
    
}
