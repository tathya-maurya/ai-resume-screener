import { useState, useEffect } from "react";
import api from "../api/axios";
import { LineChart, Line, XAxis, YAxis, Tooltip, ResponsiveContainer, CartesianGrid } from "recharts";

const HistoryPage = () => {
  const [resumes, setResumes] = useState([]);
  const [selectedResume, setSelectedResume] = useState("");
  const [history, setHistory] = useState([]);

  useEffect(() => {
    api.get("/resumes").then(({ data }) => setResumes(data));
  }, []);

  const fetchHistory = async (resumeId) => {
    setSelectedResume(resumeId);
    const { data } = await api.get(`/screening/history/${resumeId}`);
    setHistory(data);
  };

  const chartData = history.map((h) => ({
    attempt: `#${h.attemptNumber}`,
    score: h.scoreAttempt,
  }));

  return (
    <div className="max-w-3xl mx-auto px-6 py-10">
      <h1 className="text-2xl font-bold text-gray-800 mb-6">Score History</h1>

      <div className="bg-white rounded-2xl border border-gray-200 p-6 space-y-6">
        <div>
          <label className="text-sm font-medium text-gray-700 mb-2 block">Select Resume</label>
          <select
            className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
            value={selectedResume}
            onChange={(e) => fetchHistory(e.target.value)}
          >
            <option value="">-- Choose a resume --</option>
            {resumes.map((r) => (
              <option key={r.id} value={r.id}>{r.candidateName} — {r.fileName}</option>
            ))}
          </select>
        </div>

        {history.length > 0 ? (
          <>
            <ResponsiveContainer width="100%" height={250}>
              <LineChart data={chartData}>
                <CartesianGrid strokeDasharray="3 3" />
                <XAxis dataKey="attempt" />
                <YAxis domain={[0, 100]} />
                <Tooltip />
                <Line type="monotone" dataKey="score" stroke="#2563eb" strokeWidth={2} dot={{ r: 4 }} />
              </LineChart>
            </ResponsiveContainer>
            <div className="space-y-2">
              {history.map((h) => (
                <div key={h.id} className="flex items-center justify-between p-3 bg-gray-50 rounded-lg text-sm">
                  <span className="text-gray-600">Attempt #{h.attemptNumber}</span>
                  <span className="font-semibold text-blue-600">{h.scoreAttempt} / 100</span>
                  <span className="text-gray-400 text-xs">{new Date(h.createdAt).toLocaleDateString()}</span>
                </div>
              ))}
            </div>
          </>
        ) : selectedResume ? (
          <p className="text-gray-500 text-sm">No history found for this resume.</p>
        ) : null}
      </div>
    </div>
  );
};

export default HistoryPage;
