import React, { useState } from 'react';

export default function App() {
  const [country, setCountry] = useState('');
  const [players, setPlayers] = useState([]);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');
  const [validationError, setValidationError] = useState('');

  const handleSearch = () => {
    setValidationError('');
    setPlayers([]);
    setError('');

    if (!country.trim()) {
      setValidationError('Please enter a country name first!');
      return;
    }

    setLoading(true);

    
    fetch(`http://localhost:8080/api/players/search?country=${encodeURIComponent(country.trim())}`)
      .then((response) => {
        if (!response.ok) throw new Error('Failed to fetch records from server.');
        return response.json();
      })
      .then((data) => {
        setLoading(false);
        if (data.length === 0) {
          setError(`No players found registered under "${country}".`);
        } else {
          setPlayers(data);
        }
      })
      .catch((err) => {
        setLoading(false);
        setError('Error connecting to Backend! Ensure your Spring Boot backend is running with @CrossOrigin active.');
        console.error(err);
      });
  };

  const handleKeyPress = (e) => {
    if (e.key === 'Enter') {
      handleSearch();
    }
  };

  return (
    <div className="app-wrapper">
      <style>{`
        .app-wrapper {
          min-height: 100vh;
          background: linear-gradient(135deg, #0f172a 0%, #1e293b 100%);
          color: #f8fafc;
          font-family: 'Poppins', sans-serif;
          padding: 2rem;
          display: flex;
          justify-content: center;
        }

        .container {
          width: 100%;
          max-width: 1000px;
          margin-top: 2rem;
        }

        header {
          text-align: center;
          margin-bottom: 3rem;
        }

        header h1 {
          font-size: 2.5rem;
          font-weight: 700;
          letter-spacing: -1px;
          margin: 0;
          display: flex;
          align-items: center;
          justify-content: center;
          gap: 0.75rem;
          line-height: 1.4; /* Prevents font ascenders from being clipped */
          padding: 0.2rem 0; /* Gives safe layout padding */
        }

        .emoji {
          display: inline-block;
          filter: drop-shadow(0 2px 10px rgba(56, 189, 248, 0.4));
        }

        .gradient-text {
          background: linear-gradient(to right, #38bdf8, #818cf8);
          -webkit-background-clip: text;
          -webkit-text-fill-color: transparent;
          display: inline-block;
        }

        header p {
          color: #94a3b8;
          margin-top: 0.5rem;
          font-size: 1rem;
        }

        .search-box-wrapper {
          display: flex;
          flex-direction: column;
          gap: 0.5rem;
          margin-bottom: 3rem;
        }

        .search-box {
          display: flex;
          gap: 1rem;
          background: #1e293b;
          padding: 0.75rem;
          border-radius: 50px;
          box-shadow: 0 10px 25px -5px rgba(0, 0, 0, 0.3);
          border: 1px solid #334155;
        }

        .search-box input {
          flex: 1;
          background: transparent;
          border: none;
          outline: none;
          padding: 0 1.5rem;
          color: #fff;
          font-size: 1rem;
        }

        .search-box input::placeholder {
          color: #64748b;
        }

        .search-box button {
          background: linear-gradient(to right, #2563eb, #4f46e5);
          color: white;
          border: none;
          padding: 0.75rem 2rem;
          border-radius: 50px;
          font-weight: 600;
          cursor: pointer;
          transition: transform 0.2s, opacity 0.2s;
        }

        .search-box button:hover {
          transform: translateY(-1px);
          opacity: 0.9;
        }

        .validation-warn {
          color: #fbbf24;
          font-size: 0.9rem;
          text-align: center;
          margin-top: 0.25rem;
          font-weight: 500;
        }

        .results-grid {
          display: grid;
          grid-template-columns: repeat(auto-fill, minmax(280px, 1fr));
          gap: 1.5rem;
        }

        .player-card {
          background: #1e293b;
          border: 1px solid #334155;
          border-radius: 16px;
          padding: 1.5rem;
          position: relative;
          overflow: hidden;
          transition: transform 0.3s, border-color 0.3s;
        }

        .player-card:hover {
          transform: translateY(-5px);
          border-color: #4f46e5;
        }

        .jersey-badge {
          position: absolute;
          top: 1rem;
          right: 1rem;
          background: rgba(56, 189, 248, 0.1);
          color: #38bdf8;
          padding: 0.25rem 0.75rem;
          border-radius: 20px;
          font-size: 0.85rem;
          font-weight: 700;
        }

        .player-name {
          font-size: 1.25rem;
          font-weight: 600;
          margin-bottom: 0.25rem;
          color: #fff;
        }

        .player-role {
          font-size: 0.85rem;
          color: #818cf8;
          text-transform: uppercase;
          font-weight: 600;
          letter-spacing: 0.5px;
          margin-bottom: 1rem;
        }

        .description {
          font-size: 0.9rem;
          color: #94a3b8;
          font-style: italic;
          line-height: 1.4;
          margin-bottom: 1rem;
        }

        .card-info {
          display: flex;
          justify-content: space-between;
          border-top: 1px solid #334155;
          padding-top: 0.75rem;
          font-size: 0.9rem;
          color: #94a3b8;
        }

        .card-info span strong {
          color: #e2e8f0;
        }

        .state-message {
          text-align: center;
          padding: 2rem;
          font-weight: 500;
          font-size: 1.1rem;
        }

        .error-msg {
          color: #f87171;
        }
      `}</style>

      {}
      <div className="container">
        <header>
          {}
          <h1>
            <span className="emoji">🏏</span>
            <span className="gradient-text">Cricket Squad Finder</span>
          </h1>
          <p>Search live database records by country name using dynamic state hooks</p>
        </header>

        <div className="search-box-wrapper">
          <div className="search-box">
            <input
              type="text"
              placeholder="Enter Country (e.g., India, England, Australia)..."
              value={country}
              onChange={(e) => setCountry(e.target.value)}
              onKeyDown={handleKeyPress}
            />
            <button onClick={handleSearch}>Search Squad</button>
          </div>
          {validationError && <div className="validation-warn">⚠️ {validationError}</div>}
        </div>

        {loading && <div className="state-message">Searching database dynamically...</div>}
        
        {error && <div className="state-message error-msg">{error}</div>}

        <div className="results-grid">
          {players.map((player) => (
            <div className="player-card" key={player.playerId}>
              <div className="jersey-badge">#{player.jerseyNumber}</div>
              <div className="player-name">{player.playerName}</div>
              <div className="player-role">{player.role}</div>
              <p className="description">"{player.description || 'No description provided'}"</p>
              <div className="card-info">
                <span>Matches: <strong>{player.totalMatches}</strong></span>
                <span>Team: <strong>{player.teamName}</strong></span>
              </div>
            </div>
          ))}
        </div>
      </div>
    </div>
  );
}