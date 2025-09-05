// src/pages/Teams.jsx

import React, { useState, useEffect } from "react";
import api from "../axiosConfig";
import DataTable from "../components/DataTable";
import CrudModal from "../components/CrudModal";

function Teams() {
  const [teams, setTeams] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingTeam, setEditingTeam] = useState(null);

  const fetchTeams = async () => {
    try {
      const response = await api.get('/teams');
      setTeams(response.data);
    } catch (error) {
      console.error("Error fetching teams:", error);
    }
  };

  useEffect(() => {
    fetchTeams();
  }, []);

  const handleOpenModal = (team = null) => {
    setEditingTeam(team); 
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
    setEditingTeam(null);
  };

  const handleSaveTeam = async (formData) => {
    // Prepare the payload to match what the backend TeamDTO expects
    const teamPayload = {
      name: formData.name,
      coach: formData.coach,
      country: formData.country,
      status: formData.status,
    };

    try {
      if (editingTeam) {
        await api.put(`/teams/${editingTeam.id}`, teamPayload);
      } else {
        await api.post('/teams', teamPayload);
      }
      fetchTeams();
      handleCloseModal();
    } catch (error) {
      console.error("Error saving team:", error);
    }
  };

  const handleDeleteTeam = async (teamId) => {
    if (window.confirm("Are you sure you want to delete this team?")) {
      try {
        await api.delete(`/teams/${teamId}`);
        fetchTeams();
      } catch (error) {
        console.error("Error deleting team:", error);
      }
    }
  };

  // ✅ UPDATED: Map all the new fields from the API
  const formattedTeams = teams.map(team => ({
    id: team.teamId,
    name: team.name,
    coach: team.coach,
    country: team.country,
    status: team.status,
  }));

  // ✅ UPDATED: Define the new columns for the table
  const columns = ["ID", "Name", "Coach", "Country", "Status"];
  
  // ✅ UPDATED: Define the new fields for the Add/Edit modal
  const fields = ["Name", "Coach", "Country", "Status"];

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <h1>Teams Management</h1>
        <button onClick={() => handleOpenModal()} className="btn btn-save" style={{ padding: '0.6rem 1.2rem'}}>
          Add New Team
        </button>
      </div>

      <DataTable
        columns={columns}
        data={formattedTeams}
        onEdit={handleOpenModal}
        onDelete={handleDeleteTeam}
      />

      <CrudModal
        isOpen={isModalOpen}
        onClose={handleCloseModal}
        onSave={handleSaveTeam}
        initialData={editingTeam}
        fields={fields}
      />
    </div>
  );
}

export default Teams;