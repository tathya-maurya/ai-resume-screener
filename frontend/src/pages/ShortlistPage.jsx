import { useState, useEffect } from "react";
import api from "../api/axios";
import toast from "react-hot-toast";
import { Trash2 } from "lucide-react";

const decisions = ["ALL", "ACCEPT", "MAYBE", "REJECT"];

const badge = (d) => {
  if (d === "ACCEPT") return "bg-green-100 text-green-700";
  if (d === "MAYBE") return "bg-yellow-100 text-yellow-700";
  return "bg-red-100 text-red-700";
};

const ShortlistPage = () => {
  const [shortlist, setShortlist] = useState([]);
  const [filter, setFilter] = useState("ALL");

  useEffect(() => { fetchShortlist(); }, []);

  const fetchShortlist = async () => {
    const { data } = await api.get("/shortlist");
    setShortlist(data);
  };

  const handleDelete = async (id) => {
    await api.delete(`/shortlist/${id}`);
    toast.success("Removed");
    fetchShortlist();
  };

  const filtered = filter === "ALL"
    ? shortlist
    : shortlist.filter((s) => s.decision === filter);

  return (
    <div className="max-w-3xl mx-auto px-6 py-10">
      <h1 className="text-2xl font-bold text-gray-800 mb-6">Shortlist</h1>

      <div className="flex gap-2 mb-6">
        {decisions.map((d) => (
          <button key={d} onClick={() => setFilter(d)}
            className={`px-4 py-1.5 rounded-full text-sm font-medium transition ${
              filter === d ? "bg-blue-600 text-white" : "bg-gray-100 text-gray-600 hover:bg-gray-200"
            }`}
          >
            {d}
          </button>
        ))}
      </div>

      <div className="space-y-3">
        {filtered.length === 0 && <p className="text-gray-500 text-sm">No candidates in this category.</p>}
        {filtered.map((s) => (
          <div key={s.id} className="bg-white rounded-xl border border-gray-200 p-4 flex items-center justify-between gap-4">
            <div className="flex-1">
              <div className="flex items-center gap-3 mb-1">
                <h3 className="font-semibold text-gray-800">{s.candidateName}</h3>
                <span className={`text-xs px-2 py-0.5 rounded-full font-medium ${badge(s.decision)}`}>
                  {s.decision}
                </span>
              </div>
              <p className="text-sm text-gray-500">Match Score: <strong>{s.matchScore}</strong> · Verdict: <strong>{s.verdict}</strong></p>
              {s.recruiterNotes && <p className="text-xs text-gray-400 mt-1">Note: {s.recruiterNotes}</p>}
            </div>
            <button onClick={() => handleDelete(s.id)} className="text-red-400 hover:text-red-600">
              <Trash2 size={16} />
            </button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default ShortlistPage;
