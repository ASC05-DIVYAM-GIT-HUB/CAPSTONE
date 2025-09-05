// src/components/DataTable.jsx

import React from "react";
import "./components.css";

const DataTable = ({ columns, data, onEdit, onDelete }) => {

  if (!Array.isArray(data)) {
    return (
      <table className="data-table">
        <thead>
          <tr>
            {columns.map((col, idx) => (<th key={idx}>{col}</th>))}
            <th>Actions</th>
          </tr>
        </thead>
        <tbody>
          <tr>
            <td colSpan={columns.length + 1} className="text-center no-data-cell">
              Loading data or an error occurred...
            </td>
          </tr>
        </tbody>
      </table>
    );
  }

  
  return (
    <table className="data-table">
      <thead>
        <tr>
          {columns.map((col, idx) => (
            <th key={idx}>{col}</th>
          ))}
          <th>Actions</th>
        </tr>
      </thead>
      <tbody>
        {data.length > 0 ? (
          data.map((row) => ( // Using row.id as the key is more reliable
            <tr key={row.id}> 
              {columns.map((col, i) => (
                <td key={i}>{row[col.toLowerCase()]}</td>
              ))}
              <td className="actions-cell">
                <button onClick={() => onEdit(row)} className="btn btn-edit">
                  Edit
                </button>
                <button onClick={() => onDelete(row.id)} className="btn btn-delete">
                  Delete
                </button>
              </td>
            </tr>
          ))
        ) : (
          <tr>
            <td colSpan={columns.length + 1} className="text-center no-data-cell">
              No data available
            </td>
          </tr>
        )}
      </tbody>
    </table>
  );
};

export default DataTable;