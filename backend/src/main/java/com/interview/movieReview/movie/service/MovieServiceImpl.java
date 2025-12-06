package com.interview.movieReview.movie.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.interview.movieReview.movie.Movie;
import com.interview.movieReview.movie.MovieRepository;
import com.interview.movieReview.movie.dto.MovieMapper;
import com.interview.movieReview.movie.dto.MovieRequest;
import com.interview.movieReview.movie.dto.MovieResponse;
import com.interview.movieReview.review.Review;
import com.interview.movieReview.review.ReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MovieServiceImpl implements MovieService {

    private final MovieRepository movieRepository;
    private final ReviewRepository reviewRepository;

    @Override
    public List<MovieResponse> getAllMovies() {
        return movieRepository.findAll().stream()
                .map(MovieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MovieResponse getMovieById(Long id) {
        Optional<Movie> movieOpt = movieRepository.findById(id);
        return movieOpt.map(MovieMapper::toDto).orElse(null);
    }

    @Override
    public List<MovieResponse> searchByTitle(String title) {
        return movieRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(MovieMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public MovieResponse saveMovie(MovieRequest request) {
        Movie movie = new Movie();
        movie.setTitle(request.getTitle());
        movie.setGenre(request.getGenre());
        movie.setDescription(request.getDescription());
        movie.setDirector(request.getDirector());

        if (request.getReleaseDate() != null && !request.getReleaseDate().isEmpty()) {
            movie.setReleaseDate(java.time.LocalDate.parse(request.getReleaseDate()));
        }

        if (request.getReviewIds() != null && !request.getReviewIds().isEmpty()) {
            List<Review> reviews = reviewRepository.findAllById(request.getReviewIds());

            reviews.forEach(r -> r.setMovie(movie));

            movie.setReviews(reviews);
        }

        Movie savedMovie = movieRepository.save(movie);
        return MovieMapper.toDto(savedMovie);
    }

    @Override
    public void deleteMovie(Long id) {
        movieRepository.deleteById(id);
    }
}
