import { useState } from "react";
import "./App.css";

function App() {
  const [movieName, setMovieName] = useState("");
  const [rating, setRating] = useState(5);
  const [movies, setMovies] = useState([]);
  const [search, setSearch] = useState("");

  const addMovie = () => {
    if (movieName.trim() === "") {
      alert("Movie name cannot be empty!");
      return;
    }

    setMovies([
      ...movies,
      {
        id: Date.now(),
        name: movieName,
        rating: rating,
      },
    ]);

    setMovieName("");
    setRating(5);
  };

  const deleteMovie = (id) => {
    setMovies(movies.filter((movie) => movie.id !== id));
  };

  const clearAll = () => {
    setMovies([]);
  };

  const filteredMovies = movies.filter((movie) =>
    movie.name.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="app">
      <h1>🎬 Movie Watchlist</h1>
      <p className="subtitle">Track movies you want to watch</p>

      {/* Add Movie Card */}
      <div className="card">
        <label>Movie Name</label>
        <input
          type="text"
          placeholder="Enter movie name..."
          value={movieName}
          onChange={(e) => setMovieName(e.target.value)}
        />

        <label>Rating</label>
        <select
          value={rating}
          onChange={(e) => setRating(Number(e.target.value))}
        >
          {[1, 2, 3, 4, 5].map((r) => (
            <option key={r} value={r}>
              {"⭐".repeat(r)} ({r} stars)
            </option>
          ))}
        </select>

        <button className="add-btn" onClick={addMovie}>
          + Add to Watchlist
        </button>
      </div>

      {/* Search */}
      <div className="search-box">
        <input
          type="text"
          placeholder="Search movies..."
          value={search}
          onChange={(e) => setSearch(e.target.value)}
        />
      </div>

      {/* Count & Clear */}
      <div className="header-row">
        <span>
          Movies in Watchlist: <b>{movies.length}</b>
        </span>
        {movies.length > 0 && (
          <button className="clear-btn" onClick={clearAll}>
            Clear All
          </button>
        )}
      </div>

      {/* Empty states */}
      {movies.length === 0 && (
        <p className="empty">Your watchlist is empty. Add your first movie!</p>
      )}

      {movies.length > 0 && filteredMovies.length === 0 && (
        <p className="empty">
          No movies found. Try a different search!
        </p>
      )}

      {/* Movie List */}
      {filteredMovies.map((movie) => (
        <div className="movie-card" key={movie.id}>
          <div>
            <h3>{movie.name}</h3>
            <p className="stars">{"⭐".repeat(movie.rating)}</p>
          </div>
          <button
            className="delete-btn"
            onClick={() => deleteMovie(movie.id)}
          >
            🗑
          </button>
        </div>
      ))}
    </div>
  );
}

export default App;
