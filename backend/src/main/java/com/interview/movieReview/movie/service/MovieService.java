package com.interview.movieReview.movie.service;

import java.util.List;

import com.interview.movieReview.movie.dto.MovieRequest;
import com.interview.movieReview.movie.dto.MovieResponse;

public interface MovieService {

    public void deleteMovie(Long id);

    public List<MovieResponse> searchByTitle(String title);

    public MovieResponse getMovieById(Long id);

    public MovieResponse saveMovie(MovieRequest request);

    public List<MovieResponse> getAllMovies();
    
}
