// src/pages/Matches.jsx

import React, { useState, useEffect } from "react";
import api from "../axiosConfig";
import DataTable from "../components/DataTable";
import CrudModal from "../components/CrudModal";

function Matches() {
  const [matches, setMatches] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingMatch, setEditingMatch] = useState(null);

  const fetchMatches = async () => {
    try {
      const response = await api.get('/matches');
      setMatches(response.data);
    } catch (error) {
      console.error("Error fetching matches:", error);
    }
  };

  useEffect(() => {
    fetchMatches();
  }, []);

  const handleOpenModal = (match = null) => {
    // Pass the raw, unformatted match data to the modal for editing
    const initialData = match ? {
      id: match.id,
      hometeamid: match.raw_hometeamid,
      awayteamid: match.raw_awayteamid,
      tournamentid: match.raw_tournamentid,
      matchdate: match.raw_matchdate,
      venue: match.raw_venue,
      status: match.raw_status,
    } : null;

    setEditingMatch(initialData);
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
    setEditingMatch(null);
  };

  const handleSaveMatch = async (formData) => {
    // Prepare payload to match the backend DTO
    const matchPayload = {
      homeTeamId: formData.hometeamid,
      awayTeamId: formData.awayteamid,
      tournamentId: formData.tournamentid,
      matchDate: formData.matchdate, // Expects ISO format e.g., 2026-01-20T21:00:00
      venue: formData.venue,
      status: formData.status,
    };

    try {
      if (editingMatch) {
        await api.put(`/matches/${editingMatch.id}`, matchPayload);
      } else {
        await api.post('/matches', matchPayload);
      }
      fetchMatches();
      handleCloseModal();
    } catch (error) {
      console.error("Error saving match:", error);
    }
  };

  const handleDeleteMatch = async (matchId) => {
    if (window.confirm("Are you sure you want to delete this match?")) {
      try {
        await api.delete(`/matches/${matchId}`);
        fetchMatches();
      } catch (error) {
        console.error("Error deleting match:", error);
      }
    }
  };

  // --- Data Formatting ---
  const formattedMatches = matches.map(match => ({
    // Formatted data for display in the table
    id: match.matchId,
    hometeamid: `Home: ${match.homeTeamId}`, // Example of adding context
    awayteamid: `Away: ${match.awayTeamId}`,
    tournamentid: match.tournamentId,
    // Format the date to be more human-readable
    matchdate: new Date(match.matchDate).toLocaleString('en-IN', {
      year: 'numeric', month: 'short', day: 'numeric', hour: '2-digit', minute: '2-digit'
    }),
    venue: match.venue,
    status: match.status,

    // Raw data for the edit modal to use
    raw_hometeamid: match.homeTeamId,
    raw_awayteamid: match.awayTeamId,
    raw_tournamentid: match.tournamentId,
    raw_matchdate: match.matchDate,
    raw_venue: match.venue,
    raw_status: match.status,
  }));

  const columns = ["ID", "HomeTeamID", "AwayTeamID", "TournamentID", "MatchDate", "Venue", "Status"];
  const fields = ["HomeTeamID", "AwayTeamID", "TournamentID", "MatchDate", "Venue", "Status"];

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <h1>Matches Management</h1>
        <button onClick={() => handleOpenModal()} className="btn btn-save" style={{ padding: '0.6rem 1.2rem'}}>
          Add New Match
        </button>
      </div>

      <DataTable
        columns={columns}
        data={formattedMatches}
        onEdit={handleOpenModal}
        onDelete={handleDeleteMatch}
      />

      <CrudModal
        isOpen={isModalOpen}
        onClose={handleCloseModal}
        onSave={handleSaveMatch}
        initialData={editingMatch}
        fields={fields}
      />
    </div>
  );
}

export default Matches;