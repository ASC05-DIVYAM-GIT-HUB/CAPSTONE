// src/components/CrudModal.jsx

import React, { useState, useEffect } from "react";
import "./components.css"; // Import the new CSS file

const CrudModal = ({ isOpen, onClose, onSave, initialData, fields }) => {
  const [formData, setFormData] = useState({});

  useEffect(() => {
    setFormData(initialData || {});
  }, [initialData]);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSave(formData);
  };

  if (!isOpen) return null;

  return (
    <div className="modal-overlay">
      <div className="modal-content">
        <h2 className="modal-header">
          {initialData ? "Edit Record" : "Add New Record"}
        </h2>
        <form onSubmit={handleSubmit} className="modal-form">
          {fields.map((field, idx) => (
            <div key={idx}>
              <label>{field}</label>
              <input
                type="text"
                name={field.toLowerCase()}
                value={formData[field.toLowerCase()] || ""}
                onChange={handleChange}
              />
            </div>
          ))}
          <div className="modal-actions">
            <button type="button" onClick={onClose} className="btn btn-cancel">
              Cancel
            </button>
            <button type="submit" className="btn btn-save">
              Save
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default CrudModal;