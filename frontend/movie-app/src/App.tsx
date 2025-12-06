import { useState, useEffect } from 'react';
import { api } from './api';
import { AuthProvider, useAuth } from './AuthContext';
import { Movie, Review } from './types';
import { LucideMenu, LucideSearch, LucideStar, LucideX } from 'lucide-react'; // Mock icons if needed

// --- SUB-COMPONENTS ---

const LoginModal = ({ onClose }: { onClose: () => void }) => {
  const { loginUser } = useAuth();
  const [username, setUsername] = useState('testuser');
  const [password, setPassword] = useState('password123');
  const [error, setError] = useState('');

  const handleLogin = async (e: React.FormEvent) => {
    e.preventDefault();
    try {
      const data = await api.login({ username, password });
      loginUser(data.token);
      onClose();
    } catch (err) {
      setError('Invalid credentials');
    }
  };

  return (
    <div className="modal-overlay">
      <div className="login-box">
        <div className="flex-between" style={{ marginBottom: 20 }}>
          <h2 className="text-xl font-bold">Sign In</h2>
          <button onClick={onClose} className="btn-danger" style={{border:0}}>✕</button>
        </div>
        <form onSubmit={handleLogin}>
          {error && <p className="text-red text-sm" style={{marginBottom:10}}>{error}</p>}
          <div style={{marginBottom: 15}}>
            <input placeholder="Username" value={username} onChange={e => setUsername(e.target.value)} />
          </div>
          <div style={{marginBottom: 25}}>
            <input type="password" placeholder="Password" value={password} onChange={e => setPassword(e.target.value)} />
          </div>
          <button className="btn btn-primary" style={{width: '100%'}}>Sign In</button>
        </form>
      </div>
    </div>
  );
};

const MovieDetailModal = ({ movie, onClose }: { movie: Movie; onClose: () => void }) => {
  const { isAuthenticated } = useAuth();
  const [reviews, setReviews] = useState<Review[]>([]);
  const [newReview, setNewReview] = useState('');
  const [rating, setRating] = useState(5);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadReviews();
  }, [movie.id]);

  const loadReviews = async () => {
    try {
      const { data } = await api.getReviewsByMovie(movie.id);
      setReviews(data);
    } catch (e) { console.error(e); } finally { setLoading(false); }
  };

  const handleSubmitReview = async (e: React.FormEvent) => {
    e.preventDefault();
    if (!newReview.trim()) return;
    try {
      await api.createReview({
        movieId: movie.id,
        userId: 3, 
        content: newReview,
        rating
      });
      setNewReview('');
      loadReviews();
    } catch (e) { alert('Failed to post review'); }
  };

  return (
    <div className="modal-overlay" onClick={(e) => e.target === e.currentTarget && onClose()}>
      <div className="modal">
        <button className="close-btn" onClick={onClose}>&times;</button>
        
        <div className="modal-header">
          <div>
            <span className="text-red text-sm font-bold uppercase">{movie.genre}</span>
            <h1 className="text-4xl font-bold" style={{textShadow: '0 2px 4px rgba(0,0,0,0.8)'}}>{movie.title}</h1>
            <p style={{marginTop: 10, maxWidth: '80%'}}>{movie.description}</p>
            <p className="text-sm text-gray-400 mt-2">Dir. {movie.director} • {movie.releaseDate}</p>
          </div>
        </div>

        <div style={{ padding: 30 }}>
          <div className="flex-between mb-4" style={{ marginBottom: 20 }}>
            <h3 className="text-xl font-bold">Community Reviews ({reviews.length})</h3>
            <div className="text-yellow-500 font-bold text-xl">
               ★ {reviews.length > 0 ? (reviews.reduce((acc, r) => acc + r.rating, 0) / reviews.length).toFixed(1) : 'N/A'}
            </div>
          </div>

          {/* Review Form */}
          {isAuthenticated ? (
            <form onSubmit={handleSubmitReview} style={{ background: '#222', padding: 15, borderRadius: 8, marginBottom: 30 }}>
              <div className="flex gap-2 mb-2">
                 <select value={rating} onChange={e => setRating(Number(e.target.value))} style={{ width: 100 }}>
                   <option value="5">★★★★★</option>
                   <option value="4">★★★★</option>
                   <option value="3">★★★</option>
                   <option value="2">★★</option>
                   <option value="1">★</option>
                 </select>
                 <input 
                    placeholder="Write your thoughts..." 
                    value={newReview} 
                    onChange={e => setNewReview(e.target.value)} 
                    style={{ flex: 1 }}
                 />
                 <button className="btn btn-primary">Post</button>
              </div>
            </form>
          ) : (
            <div style={{ background: '#222', padding: 15, borderRadius: 8, marginBottom: 30, textAlign: 'center', color: '#999' }}>
              Sign in to write a review.
            </div>
          )}

          {/* Reviews List */}
          {loading ? <p>Loading reviews...</p> : (
            <div className="reviews-list">
              {reviews.map(r => (
                <div key={r.id} className="review-item">
                  <div className="flex-between">
                     <span className="font-bold text-gray-300">User #{r.userId}</span>
                     <span className="text-yellow-500">{'★'.repeat(r.rating)}</span>
                  </div>
                  <p className="mt-2 text-gray-400">{r.content}</p>
                </div>
              ))}
              {reviews.length === 0 && <p className="text-gray-500">No reviews yet. Be the first!</p>}
            </div>
          )}
        </div>
      </div>
    </div>
  );
};

// --- MAIN DASHBOARD ---

function Dashboard() {
  const { isAuthenticated, logoutUser } = useAuth();
  const [movies, setMovies] = useState<Movie[]>([]);
  const [selectedMovie, setSelectedMovie] = useState<Movie | null>(null);
  const [showLogin, setShowLogin] = useState(false);
  const [search, setSearch] = useState('');

  useEffect(() => {
    fetchMovies();
  }, []);

  const fetchMovies = async (query = '') => {
    try {
      const { data } = query 
        ? await api.searchMovies(query) 
        : await api.getAllMovies();
      setMovies(data);
    } catch (e) { console.error(e); }
  };

  const handleDeleteMovie = async (e: React.MouseEvent, id: number) => {
    e.stopPropagation();
    if (!confirm('Are you sure?')) return;
    try {
      await api.deleteMovie(id);
      fetchMovies(search);
    } catch (err) { alert('Failed to delete'); }
  };

  const handleCreateMockMovie = async () => {
    if (!isAuthenticated) return setShowLogin(true);
    try {
      await api.createMovie({
        title: "New Movie " + Math.floor(Math.random() * 100),
        genre: ["Action", "Sci-Fi", "Drama"][Math.floor(Math.random()*3)],
        director: "Unknown Director",
        description: "A placeholder description for this newly added movie.",
        releaseDate: "2024-01-01"
      });
      fetchMovies(search);
    } catch (e) { alert('Error creating movie'); }
  };

  return (
    <div className="app">
      <header>
        <div className="container flex-between">
          <div className="flex items-center gap-2">
             <span style={{fontSize: '1.5rem', fontWeight: 'bold', color: 'var(--accent-red)'}}>CineCritic</span>
          </div>
          <div>
            {isAuthenticated ? (
               <div className="flex gap-4 items-center">
                 <button onClick={handleCreateMockMovie} className="btn btn-secondary">+ Add Movie</button>
                 <button onClick={logoutUser} className="btn btn-danger">Logout</button>
               </div>
            ) : (
               <button onClick={() => setShowLogin(true)} className="btn btn-primary">Sign In</button>
            )}
          </div>
        </div>
      </header>

      <main className="container">
        <div className="search-hero">
          <h1 className="text-4xl font-bold mb-4">Find movies to watch & review</h1>
          <input 
            placeholder="Search for movies, genres, or directors..." 
            value={search}
            onChange={(e) => {
              setSearch(e.target.value);
              fetchMovies(e.target.value);
            }}
          />
        </div>

        <h2 className="text-xl font-bold mb-6" style={{ borderLeft: '4px solid var(--accent-red)', paddingLeft: 10 }}>
           {search ? 'Search Results' : 'Trending Now'}
        </h2>

        <div className="movie-grid">
          {movies.map(movie => (
            <div key={movie.id} className="movie-card" onClick={() => setSelectedMovie(movie)}>
               <div className="card-poster">🎬</div>
               <div className="card-content">
                  <div>
                    <h3 className="card-title">{movie.title}</h3>
                    <div className="card-meta">{movie.genre} • {movie.releaseDate.split('-')[0]}</div>
                  </div>
                  {isAuthenticated && (
                    <button 
                      className="btn-danger" 
                      style={{ marginTop: 10, alignSelf: 'flex-start' }}
                      onClick={(e) => handleDeleteMovie(e, movie.id)}
                    >
                      Delete
                    </button>
                  )}
               </div>
            </div>
          ))}
          {movies.length === 0 && <p className="text-secondary">No movies found.</p>}
        </div>
      </main>

      {/* MODALS */}
      {showLogin && <LoginModal onClose={() => setShowLogin(false)} />}
      {selectedMovie && <MovieDetailModal movie={selectedMovie} onClose={() => setSelectedMovie(null)} />}
    </div>
  );
}

export default function App() {
  return <AuthProvider><Dashboard /></AuthProvider>;
}