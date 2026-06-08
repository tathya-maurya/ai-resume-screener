import { useState, useEffect } from "react";
import { useNavigate } from "react-router-dom";
import api from "../api/axios";
import toast from "react-hot-toast";
import Loader from "../components/Loader";

const ScreeningPage = () => {
  const [resumes, setResumes] = useState([]);
  const [jds, setJds] = useState([]);
  const [selectedResume, setSelectedResume] = useState("");
  const [selectedJDs, setSelectedJDs] = useState([]);
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  useEffect(() => {
    api.get("/resumes").then(({ data }) => setResumes(data));
    api.get("/jd").then(({ data }) => setJds(data));
  }, []);

  const toggleJD = (id) => {
    setSelectedJDs((prev) =>
      prev.includes(id) ? prev.filter((j) => j !== id) : [...prev, id]
    );
  };

  const handleScreen = async () => {
    if (!selectedResume) return toast.error("Select a resume");
    if (selectedJDs.length === 0) return toast.error("Select at least one JD");
    setLoading(true);
    try {
      const { data } = await api.post("/screening", {
        resumeId: Number(selectedResume),
        jobDescriptionIds: selectedJDs,
      });
      toast.success("Screening complete!");
      navigate("/result", { state: { results: data } });
    } catch (err) {
      toast.error("Screening failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-2xl mx-auto px-6 py-10">
      <h1 className="text-2xl font-bold text-gray-800 mb-6">Screen Resume</h1>
      <div className="bg-white rounded-2xl border border-gray-200 p-6 space-y-6">

        <div>
          <label className="text-sm font-medium text-gray-700 mb-2 block">Select Resume</label>
          <select
            className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
            value={selectedResume}
            onChange={(e) => setSelectedResume(e.target.value)}
          >
            <option value="">-- Choose a resume --</option>
            {resumes.map((r) => (
              <option key={r.id} value={r.id}>{r.candidateName} — {r.fileName}</option>
            ))}
          </select>
        </div>

        <div>
          <label className="text-sm font-medium text-gray-700 mb-2 block">
            Select Job Description(s) <span className="text-gray-400">(multi-select supported)</span>
          </label>
          <div className="space-y-2 max-h-48 overflow-y-auto">
            {jds.map((jd) => (
              <label key={jd.id} className="flex items-center gap-3 p-3 border border-gray-200 rounded-lg cursor-pointer hover:bg-gray-50">
                <input type="checkbox"
                  checked={selectedJDs.includes(jd.id)}
                  onChange={() => toggleJD(jd.id)}
                  className="accent-blue-600"
                />
                <span className="text-sm text-gray-700">{jd.jobTitle} — {jd.companyName}</span>
              </label>
            ))}
          </div>
        </div>

        {loading ? <Loader text="AI is analyzing the resume..." /> : (
          <button onClick={handleScreen}
            className="w-full bg-blue-600 text-white py-2 rounded-lg font-medium hover:bg-blue-700 transition"
          >
            Run AI Screening
          </button>
        )}
      </div>
    </div>
  );
};

export default ScreeningPage;
