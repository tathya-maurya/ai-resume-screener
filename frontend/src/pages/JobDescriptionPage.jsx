import { useState, useEffect } from "react";
import api from "../api/axios";
import toast from "react-hot-toast";
import { Plus, Trash2 } from "lucide-react";

const levels = ["INTERN", "JUNIOR", "MID", "SENIOR", "LEAD"];

const JobDescriptionPage = () => {
  const [jds, setJds] = useState([]);
  const [form, setForm] = useState({ jobTitle: "", companyName: "", experienceLevel: "MID", jdText: "" });
  const [loading, setLoading] = useState(false);
  const [showForm, setShowForm] = useState(false);

  useEffect(() => { fetchJDs(); }, []);

  const fetchJDs = async () => {
    const { data } = await api.get("/jd");
    setJds(data);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setLoading(true);
    try {
      await api.post("/jd", form);
      toast.success("Job description saved!");
      setForm({ jobTitle: "", companyName: "", experienceLevel: "MID", jdText: "" });
      setShowForm(false);
      fetchJDs();
    } catch (err) {
      toast.error("Failed to save JD");
    } finally {
      setLoading(false);
    }
  };

  const handleDelete = async (id) => {
    await api.delete(`/jd/${id}`);
    toast.success("Deleted");
    fetchJDs();
  };

  return (
    <div className="max-w-3xl mx-auto px-6 py-10">
      <div className="flex items-center justify-between mb-6">
        <h1 className="text-2xl font-bold text-gray-800">Job Descriptions</h1>
        <button onClick={() => setShowForm(!showForm)}
          className="flex items-center gap-2 bg-blue-600 text-white px-4 py-2 rounded-lg text-sm hover:bg-blue-700"
        >
          <Plus size={16} /> New JD
        </button>
      </div>

      {showForm && (
        <div className="bg-white rounded-2xl border border-gray-200 p-6 mb-6">
          <form onSubmit={handleSubmit} className="space-y-4">
            <div className="grid grid-cols-2 gap-4">
              <div>
                <label className="text-sm text-gray-600 mb-1 block">Job Title *</label>
                <input type="text" required
                  className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
                  value={form.jobTitle}
                  onChange={(e) => setForm({ ...form, jobTitle: e.target.value })}
                />
              </div>
              <div>
                <label className="text-sm text-gray-600 mb-1 block">Company *</label>
                <input type="text" required
                  className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
                  value={form.companyName}
                  onChange={(e) => setForm({ ...form, companyName: e.target.value })}
                />
              </div>
            </div>
            <div>
              <label className="text-sm text-gray-600 mb-1 block">Experience Level</label>
              <select
                className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
                value={form.experienceLevel}
                onChange={(e) => setForm({ ...form, experienceLevel: e.target.value })}
              >
                {levels.map((l) => <option key={l}>{l}</option>)}
              </select>
            </div>
            <div>
              <label className="text-sm text-gray-600 mb-1 block">Job Description Text *</label>
              <textarea required rows={6}
                className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
                placeholder="Paste the full job description here..."
                value={form.jdText}
                onChange={(e) => setForm({ ...form, jdText: e.target.value })}
              />
            </div>
            <button type="submit" disabled={loading}
              className="w-full bg-blue-600 text-white py-2 rounded-lg font-medium hover:bg-blue-700 disabled:opacity-50"
            >
              {loading ? "Saving..." : "Save Job Description"}
            </button>
          </form>
        </div>
      )}

      <div className="space-y-3">
        {jds.length === 0 && <p className="text-gray-500 text-sm">No job descriptions yet.</p>}
        {jds.map((jd) => (
          <div key={jd.id} className="bg-white rounded-xl border border-gray-200 p-4 flex items-start justify-between gap-4">
            <div>
              <h3 className="font-semibold text-gray-800">{jd.jobTitle}</h3>
              <p className="text-sm text-gray-500">{jd.companyName} · {jd.experienceLevel}</p>
              <p className="text-xs text-gray-400 mt-1">{jd.jdText.substring(0, 100)}...</p>
            </div>
            <button onClick={() => handleDelete(jd.id)} className="text-red-400 hover:text-red-600">
              <Trash2 size={16} />
            </button>
          </div>
        ))}
      </div>
    </div>
  );
};

export default JobDescriptionPage;
