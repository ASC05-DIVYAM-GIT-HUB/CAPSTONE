// src/pages/Players.jsx

import React, { useState, useEffect } from "react";
import api from "../axiosConfig";
import DataTable from "../components/DataTable";
import CrudModal from "../components/CrudModal";

function Players() {
  const [players, setPlayers] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingPlayer, setEditingPlayer] = useState(null);

  // Fetches all players from the backend
  const fetchPlayers = async () => {
    try {
      const response = await api.get('/players');
      setPlayers(response.data);
    } catch (error) {
      console.error("Error fetching players:", error);
    }
  };

  // Run fetchPlayers once when the component loads
  useEffect(() => {
    fetchPlayers();
  }, []);

  // --- Modal and Form Handling ---

  // src/pages/Players.jsx

  const handleOpenModal = (player = null) => {
    // The modal uses lowercase keys, so we map the data
    const initialData = player ? {
        // ✅ FIX IS HERE: Changed player.playerId to player.playerid
        playerid: player.playerid, 
        name: player.name,
        age: player.age,
        position: player.position,
        teamid: player.teamid,
        status: player.status
    } : null;
    setEditingPlayer(initialData);
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
    setEditingPlayer(null);
  };

  const handleSavePlayer = async (formData) => {
    // Before sending to the API, map keys back to camelCase
    const playerPayload = {
        name: formData.name,
        age: Number(formData.age), // Ensure age is a number
        position: formData.position,
        teamId: formData.teamid,
        status: formData.status
    };

    try {
      if (editingPlayer) {
        // Update existing player
        await api.put(`/players/${editingPlayer.playerid}`, playerPayload);
      } else {
        // Create new player
        await api.post('/players', playerPayload);
      }
      fetchPlayers(); // Refresh the table
      handleCloseModal();
    } catch (error) {
      console.error("Error saving player:", error);
    }
  };

  const handleDeletePlayer = async (playerId) => {
    if (window.confirm("Are you sure you want to delete this player?")) {
      try {
        await api.delete(`/players/${playerId}`);
        fetchPlayers(); // Refresh the table
      } catch (error) {
        console.error("Error deleting player:", error);
      }
    }
  };

  // --- Data Formatting for the Table ---

  // The DataTable component expects data keys to be lowercase versions of the column names.
  // The API returns camelCase keys (e.g., playerId). This mapping fixes that.
  const formattedPlayers = players.map(p => ({
    id: p.playerId, // Important for the delete function
    playerid: p.playerId,
    name: p.name,
    age: p.age,
    position: p.position,
    teamid: p.teamId,
    status: p.status
  }));

  // Columns to display in the DataTable
  const columns = ["PlayerID", "Name", "Age", "Position", "TeamID", "Status"];
  // Fields for the Add/Edit modal form
  const fields = ["Name", "Age", "Position", "TeamID", "Status"];

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <h1>Players Management</h1>
        <button onClick={() => handleOpenModal()} className="btn btn-save" style={{ padding: '0.6rem 1.2rem'}}>
          Add New Player
        </button>
      </div>

      <DataTable
        columns={columns}
        data={formattedPlayers}
        onEdit={handleOpenModal}
        onDelete={handleDeletePlayer}
      />

      <CrudModal
        isOpen={isModalOpen}
        onClose={handleCloseModal}
        onSave={handleSavePlayer}
        initialData={editingPlayer}
        fields={fields}
      />
    </div>
  );
}

export default Players;