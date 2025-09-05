// src/components/Sidebar.jsx

import React from 'react';
import { NavLink } from 'react-router-dom';
import './Sidebar.css';

const Sidebar = () => {
  const navLinks = [
    { path: '/home', label: 'Home' },
    { path: '/players', label: 'Players' },
    { path: '/teams', label: 'Teams' },
    { path: '/matches', label: 'Matches' },
    { path: '/tournaments', label: 'Tournaments' },
    { path: '/tickets', label: 'Tickets' },
  ];

  return (
    <aside className="sidebar">
      <div className="sidebar-header">
        <h3>🏆 Sporting Event Sys</h3>
      </div>
      <nav className="sidebar-nav">
        {navLinks.map((link) => (
          <NavLink
            key={link.path}
            to={link.path}
            className="sidebar-link"
          >
            {link.label}
          </NavLink>
        ))}
      </nav>
    </aside>
  );
};

export default Sidebar;