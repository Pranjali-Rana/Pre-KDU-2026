import { useState } from 'react';
import { Routes, Route, useNavigate, useParams } from 'react-router-dom';
import './App.css';

const NowPlaying = () => {
  const { title } = useParams();
  return (
    <div>
      <h1>Now Playing: {decodeURIComponent(title)}</h1>
    </div>
  );
};

const PremiumRentals = () => {
  const navigate = useNavigate();
  const moviesData = [
    { title: 'Movie A' },
    { title: 'Movie B' },
    { title: 'Movie C' }
  ];

  const [movies, setMovies] = useState(
    moviesData.map(m => ({
      ...m,
      timeLeft: 10,
      isRunning: false,
      showWatchNow: false,
      intervalId: null
    }))
  );

  const startCountdown = (index) => {
    const newIntervalId = setInterval(() => {
      setMovies(prev => prev.map((m, i) => {
        if (i === index) {
          if (m.timeLeft > 1) {
            return { ...m, timeLeft: m.timeLeft - 1 };
          } else {
            clearInterval(newIntervalId);
            return { ...m, timeLeft: 0, isRunning: false, showWatchNow: true, intervalId: null };
          }
        }
        return m;
      }));
    }, 1000);

    setMovies(prev => prev.map((m, i) =>
      i === index ? { ...m, isRunning: true, showWatchNow: false, intervalId: newIntervalId } : m
    ));
  };

  const resetCountdown = (index) => {
    setMovies(prev => prev.map((m, i) => {
      if (i === index) {
        if (m.intervalId) clearInterval(m.intervalId);
        return { ...m, timeLeft: 10, isRunning: false, showWatchNow: false, intervalId: null };
      }
      return m;
    }));
  };

  return (
    <div>
      <h1>Premium Rentals</h1>
      {movies.map((movie, index) => (
        <div key={movie.title} style={{ marginBottom: '20px' }}>
          <h2>{movie.title}</h2>
          {movie.showWatchNow ? (
            <button onClick={() => navigate('/watch/' + encodeURIComponent(movie.title))}>
              Watch Now
            </button>
          ) : movie.isRunning ? (
            <div>
              <p>Countdown: {movie.timeLeft} seconds</p>
              <button onClick={() => resetCountdown(index)}>Reset</button>
            </div>
          ) : (
            <button onClick={() => startCountdown(index)}>Start Countdown</button>
          )}
        </div>
      ))}
    </div>
  );
};

function App() {
  return (
    <Routes>
      <Route path="/" element={<PremiumRentals />} />
      <Route path="/watch/:title" element={<NowPlaying />} />
    </Routes>
  );
}

export default App;
