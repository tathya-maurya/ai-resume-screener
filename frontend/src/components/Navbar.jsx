import { Link, useNavigate } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import { LogOut, FileText } from "lucide-react";

const Navbar = () => {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <nav className="bg-white border-b border-gray-200 px-6 py-4 flex items-center justify-between">
      <Link to="/dashboard" className="flex items-center gap-2 text-blue-600 font-bold text-lg">
        <FileText size={22} />
        AI Resume Screener
      </Link>
      <div className="flex items-center gap-6 text-sm text-gray-600">
        <Link to="/upload" className="hover:text-blue-600">Upload Resume</Link>
        <Link to="/jd" className="hover:text-blue-600">Job Descriptions</Link>
        <Link to="/screen" className="hover:text-blue-600">Screen</Link>
        <Link to="/shortlist" className="hover:text-blue-600">Shortlist</Link>
        <Link to="/history" className="hover:text-blue-600">History</Link>
        <div className="flex items-center gap-2 ml-2">
          <span className="text-gray-400">|</span>
          <span className="text-gray-700 font-medium">{user?.fullName}</span>
          <button onClick={handleLogout} className="text-red-500 hover:text-red-700 flex items-center gap-1 ml-1">
            <LogOut size={16} /> Logout
          </button>
        </div>
      </div>
    </nav>
  );
};

export default Navbar;
