// src/pages/Home.jsx

import React from 'react';
import './Home.css';

export default function Home() {
  return (
    <div className="home-card">
      <h1 className="home-heading">Welcome to the Dashboard! 🚀</h1>
      <p className="home-paragraph">
        You've successfully logged into the <strong>SportSys</strong> management panel.
      </p>
      <p className="home-paragraph">
        Use the navigation menu on the left to manage players, teams, matches, and more.
      </p>
    </div>
  );
}