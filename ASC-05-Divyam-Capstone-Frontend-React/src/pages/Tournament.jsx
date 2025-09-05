// src/pages/Tournaments.jsx

import React, { useState, useEffect } from "react";
import api from "../axiosConfig";
import DataTable from "../components/DataTable";
import CrudModal from "../components/CrudModal";

function Tournaments() {
  const [tournaments, setTournaments] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingTournament, setEditingTournament] = useState(null);

  const fetchTournaments = async () => {
    try {
      const response = await api.get('/tournaments');
      setTournaments(response.data);
    } catch (error) {
      console.error("Error fetching tournaments:", error);
    }
  };

  useEffect(() => {
    fetchTournaments();
  }, []);

  const handleOpenModal = (tournament = null) => {
    setEditingTournament(tournament);
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
    setEditingTournament(null);
  };

  const handleSaveTournament = async (formData) => {
    // Prepare payload to match the backend DTO
    const tournamentPayload = {
      name: formData.name,
      location: formData.location,
      startDate: formData.startdate, // Expects YYYY-MM-DD format
      endDate: formData.enddate,     // Expects YYYY-MM-DD format
      status: formData.status,
    };

    try {
      if (editingTournament) {
        await api.put(`/tournaments/${editingTournament.id}`, tournamentPayload);
      } else {
        await api.post('/tournaments', tournamentPayload);
      }
      fetchTournaments();
      handleCloseModal();
    } catch (error) {
      console.error("Error saving tournament:", error);
    }
  };

  const handleDeleteTournament = async (tournamentId) => {
    if (window.confirm("Are you sure you want to delete this tournament?")) {
      try {
        await api.delete(`/tournaments/${tournamentId}`);
        fetchTournaments();
      } catch (error) {
        console.error("Error deleting tournament:", error);
      }
    }
  };

  // --- Data Formatting ---
  const formattedTournaments = tournaments.map(t => ({
    id: t.tournamentId,
    name: t.name,
    location: t.location,
    startdate: t.startDate,
    enddate: t.endDate,
    status: t.status,
  }));

  const columns = ["ID", "Name", "Location", "StartDate", "EndDate", "Status"];
  const fields = ["Name", "Location", "StartDate", "EndDate", "Status"];

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <h1>Tournaments Management</h1>
        <button onClick={() => handleOpenModal()} className="btn btn-save" style={{ padding: '0.6rem 1.2rem'}}>
          Add New Tournament
        </button>
      </div>

      <DataTable
        columns={columns}
        data={formattedTournaments}
        onEdit={handleOpenModal}
        onDelete={handleDeleteTournament}
      />

      <CrudModal
        isOpen={isModalOpen}
        onClose={handleCloseModal}
        onSave={handleSaveTournament}
        initialData={editingTournament}
        fields={fields}
      />
    </div>
  );
}

export default Tournaments;