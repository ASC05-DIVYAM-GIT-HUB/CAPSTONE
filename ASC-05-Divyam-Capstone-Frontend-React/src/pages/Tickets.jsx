// src/pages/Tickets.jsx

import React, { useState, useEffect } from "react";
import api from "../axiosConfig";
import DataTable from "../components/DataTable";
import CrudModal from "../components/CrudModal";

function Tickets() {
  const [tickets, setTickets] = useState([]);
  const [isModalOpen, setIsModalOpen] = useState(false);
  const [editingTicket, setEditingTicket] = useState(null);

  const fetchTickets = async () => {
    try {
      const response = await api.get('/tickets');
      setTickets(response.data);
    } catch (error) {
      console.error("Error fetching tickets:", error);
    }
  };

  useEffect(() => {
    fetchTickets();
  }, []);

  const handleOpenModal = (ticket = null) => {
    setEditingTicket(ticket);
    setIsModalOpen(true);
  };

  const handleCloseModal = () => {
    setIsModalOpen(false);
    setEditingTicket(null);
  };

  const handleSaveTicket = async (formData) => {
    // Prepare payload to match the backend DTO, ensuring price is a number
    const ticketPayload = {
      matchId: formData.matchid,
      seatNumber: formData.seatnumber,
      price: Number(formData.price), // Convert price from string to number
      status: formData.status,
    };

    try {
      if (editingTicket) {
        await api.put(`/tickets/${editingTicket.id}`, ticketPayload);
      } else {
        await api.post('/tickets', ticketPayload);
      }
      fetchTickets();
      handleCloseModal();
    } catch (error) {
      console.error("Error saving ticket:", error);
    }
  };

  const handleDeleteTicket = async (ticketId) => {
    if (window.confirm("Are you sure you want to delete this ticket?")) {
      try {
        await api.delete(`/tickets/${ticketId}`);
        fetchTickets();
      } catch (error) {
        console.error("Error deleting ticket:", error);
      }
    }
  };

  // --- Data Formatting ---
  const formattedTickets = tickets.map(t => ({
    id: t.ticketId,
    matchid: t.matchId,
    seatnumber: t.seatNumber,
    price: t.price,
    status: t.status,
  }));

  const columns = ["ID", "MatchID", "SeatNumber", "Price", "Status"];
  const fields = ["MatchID", "SeatNumber", "Price", "Status"];

  return (
    <div>
      <div style={{ display: 'flex', justifyContent: 'space-between', alignItems: 'center', marginBottom: '1.5rem' }}>
        <h1>Tickets Management</h1>
        <button onClick={() => handleOpenModal()} className="btn btn-save" style={{ padding: '0.6rem 1.2rem'}}>
          Add New Ticket
        </button>
      </div>

      <DataTable
        columns={columns}
        data={formattedTickets}
        onEdit={handleOpenModal}
        onDelete={handleDeleteTicket}
      />

      <CrudModal
        isOpen={isModalOpen}
        onClose={handleCloseModal}
        onSave={handleSaveTicket}
        initialData={editingTicket}
        fields={fields}
      />
    </div>
  );
}

export default Tickets;