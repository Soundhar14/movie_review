package com.interview.movieReview.movie;

import java.time.LocalDate;
import java.util.List;

import com.interview.movieReview.review.Review;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Table(name = "movies")
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String genre;

    private LocalDate releaseDate;

    @Column(length = 1000)
    private String description;

    private String director;

    @OneToMany(mappedBy = "movie", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<Review> reviews;
    
}
