import { Link } from "react-router-dom";

const Navbar = () => {
  return (
    <nav className="bg-blue-600 p-4 text-white flex justify-between items-center">
      <h1 className="text-lg font-bold">Sports Event System</h1>
      <div className="space-x-4">
        <Link to="/home" className="hover:underline">Home</Link>
        <Link to="/players" className="hover:underline">Players</Link>
        <Link to="/teams" className="hover:underline">Teams</Link>
        <Link to="/matches" className="hover:underline">Matches</Link>
        <Link to="/tournaments" className="hover:underline">Tournaments</Link>
        <Link to="/tickets" className="hover:underline">Tickets</Link>
      </div>
    </nav>
  );
};

export default Navbar;
