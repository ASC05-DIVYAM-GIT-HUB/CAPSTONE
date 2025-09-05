// src/App.jsx
import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import Login from "./pages/Login";
import Home from "./pages/Home";
import Players from "./pages/Players";
import Teams from "./pages/Teams";
import Matches from "./pages/Matches";
import Tournaments from "./pages/Tournament";
import Tickets from "./pages/Tickets";

// Import the new AppLayout component
import AppLayout from "./components/AppLayout"; 

// ✅ PrivateRoute checks for "user"
function PrivateRoute({ children }) {
  const user = localStorage.getItem("user");
  return user ? children : <Navigate to="/" replace />; // Use replace for better history
}

export default function App() {
  return (
   <Router>
     <Routes>
       {/* Public Route */}
        <Route path="/" element={<Login />} />

        {/* Protected Routes - all wrapped inside AppLayout */}
        <Route element={<PrivateRoute><AppLayout /></PrivateRoute>}>
            <Route path="/home" element={<Home />} />
            <Route path="/players" element={<Players />} />
            <Route path="/teams" element={<Teams />} />
            <Route path="/matches" element={<Matches />} />
            <Route path="/tournaments" element={<Tournaments />} />
            <Route path="/tickets" element={<Tickets />} />
        </Route>

        {/* Fallback for any unmatched routes */}
        <Route path="*" element={<Navigate to="/home" replace />} />
      </Routes>
    </Router>
  );
}