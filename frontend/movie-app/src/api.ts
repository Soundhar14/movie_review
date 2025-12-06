import axios from 'axios';
import { AuthResponse, CreateMovieDTO, CreateReviewDTO, Movie, Review, User } from './types';

const apiClient = axios.create({
  baseURL: 'http://localhost:8080/api',
  headers: { 'Content-Type': 'application/json' },
});

apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('jwt_token');
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
  },
  (error) => Promise.reject(error)
);

export const api = {
  login: async (creds: Pick<User, 'username' | 'password'>) => {
    const response = await apiClient.post<AuthResponse>('/auth/login', creds);
    if (response.data.token) localStorage.setItem('jwt_token', response.data.token);
    return response.data;
  },
  logout: () => localStorage.removeItem('jwt_token'),

  // Movies
  getAllMovies: () => apiClient.get<Movie[]>('/movies'),
  getMovieById: (id: number) => apiClient.get<Movie>(`/movies/${id}`),
  searchMovies: (title: string) => apiClient.get<Movie[]>('/movies/search', { params: { title } }),
  createMovie: (d: CreateMovieDTO) => apiClient.post<Movie>('/movies', d),
  deleteMovie: (id: number) => apiClient.delete(`/movies/${id}`),

  // Reviews
  getReviewsByMovie: (movieId: number) => apiClient.get<Review[]>(`/reviews/movie/${movieId}`),
  createReview: (d: CreateReviewDTO) => apiClient.post<Review>('/reviews', d),
};