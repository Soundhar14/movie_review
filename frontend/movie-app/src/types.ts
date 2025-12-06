export interface User {
  id?: number;
  username: string;
  email?: string;
  password?: string;
}

export interface AuthResponse {
  token: string;
  username?: string;
  id?: number;
}

export interface Movie {
  id: number;
  title: string;
  genre: string;
  description: string;
  director: string;
  releaseDate: string;
  reviewIds: number[];
}

export interface CreateMovieDTO {
  title: string;
  genre: string;
  description: string;
  director: string;
  releaseDate: string;
}

export interface Review {
  id: number;
  movieId: number;
  userId: number;
  content: string;
  rating: number;
}

export interface CreateReviewDTO {
  movieId: number;
  userId: number;
  content: string;
  rating: number;
}