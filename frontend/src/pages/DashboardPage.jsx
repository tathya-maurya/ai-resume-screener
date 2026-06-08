import { useAuth } from "../context/AuthContext";
import { Link } from "react-router-dom";
import { Upload, FileText, Search, List, Clock, Users } from "lucide-react";

const cards = [
  { to: "/upload", icon: Upload, label: "Upload Resume", desc: "Upload a PDF resume for screening", color: "bg-blue-50 text-blue-600" },
  { to: "/jd", icon: FileText, label: "Job Descriptions", desc: "Create and manage job descriptions", color: "bg-purple-50 text-purple-600" },
  { to: "/screen", icon: Search, label: "Screen Resume", desc: "Run AI analysis on a resume", color: "bg-green-50 text-green-600" },
  { to: "/shortlist", icon: Users, label: "Shortlist", desc: "View and manage candidate decisions", color: "bg-yellow-50 text-yellow-600" },
  { to: "/history", icon: Clock, label: "History", desc: "Track resume score improvements", color: "bg-red-50 text-red-600" },
];

const DashboardPage = () => {
  const { user } = useAuth();

  return (
    <div className="max-w-5xl mx-auto px-6 py-10">
      <div className="mb-8">
        <h1 className="text-2xl font-bold text-gray-800">Welcome, {user?.fullName} 👋</h1>
        <p className="text-gray-500 mt-1">What would you like to do today?</p>
      </div>
      <div className="grid grid-cols-1 sm:grid-cols-2 lg:grid-cols-3 gap-5">
        {cards.map(({ to, icon: Icon, label, desc, color }) => (
          <Link key={to} to={to}
            className="bg-white rounded-xl border border-gray-200 p-6 hover:shadow-md transition flex flex-col gap-3"
          >
            <div className={`w-10 h-10 rounded-lg flex items-center justify-center ${color}`}>
              <Icon size={20} />
            </div>
            <div>
              <h3 className="font-semibold text-gray-800">{label}</h3>
              <p className="text-sm text-gray-500 mt-1">{desc}</p>
            </div>
          </Link>
        ))}
      </div>
    </div>
  );
};

export default DashboardPage;
