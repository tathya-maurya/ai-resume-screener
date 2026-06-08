import { useLocation, useNavigate } from "react-router-dom";
import { useState } from "react";
import api from "../api/axios";
import toast from "react-hot-toast";
import ScoreCard from "../components/ScoreCard";
import ResultSection from "../components/ResultSection";

const ResultPage = () => {
  const { state } = useLocation();
  const navigate = useNavigate();
  const results = state?.results || [];
  const [activeTab, setActiveTab] = useState(0);
  const [decision, setDecision] = useState("");
  const [notes, setNotes] = useState("");

  if (!results.length) {
    return (
      <div className="text-center py-20 text-gray-500">
        No results found. <button onClick={() => navigate("/screen")} className="text-blue-600">Go back</button>
      </div>
    );
  }

  const r = results[activeTab];

  const handleShortlist = async () => {
    if (!decision) return toast.error("Select a decision");
    try {
      await api.post("/shortlist", {
        screeningResultId: r.id,
        resumeId: r.resumeId,
        decision,
        recruiterNotes: notes,
      });
      toast.success("Added to shortlist!");
    } catch {
      toast.error("Failed to shortlist");
    }
  };

  return (
    <div className="max-w-3xl mx-auto px-6 py-10">
      <h1 className="text-2xl font-bold text-gray-800 mb-2">Screening Results</h1>
      <p className="text-gray-500 text-sm mb-6">{r.candidateName}</p>

      {results.length > 1 && (
        <div className="flex gap-2 mb-6 overflow-x-auto">
          {results.map((res, i) => (
            <button key={i} onClick={() => setActiveTab(i)}
              className={`px-4 py-2 rounded-full text-sm font-medium whitespace-nowrap transition ${
                activeTab === i ? "bg-blue-600 text-white" : "bg-gray-100 text-gray-600 hover:bg-gray-200"
              }`}
            >
              {res.jobTitle}
            </button>
          ))}
        </div>
      )}

      <div className="space-y-5">
        <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
          <ScoreCard score={r.matchScore} verdict={r.verdict} />
          <div className="bg-gray-50 rounded-xl border border-gray-200 p-4 flex flex-col gap-2 text-sm">
            <p><span className="text-gray-500">Job Title:</span> <strong>{r.jobTitle}</strong></p>
            <p><span className="text-gray-500">Company:</span> <strong>{r.companyName}</strong></p>
            <p><span className="text-gray-500">ATS Score:</span> <strong>{r.atsCompatibilityScore}</strong></p>
            <p><span className="text-gray-500">Seniority:</span> <strong>{r.seniorityLevelMatch}</strong></p>
          </div>
        </div>

        <ResultSection title="✅ Matched Skills" content={r.matchedSkills} color="green" />
        <ResultSection title="❌ Missing Keywords" content={r.missingKeywords} color="red" />
        <ResultSection title="🔍 Gap Analysis" content={r.gapAnalysis} color="yellow" />
        <ResultSection title="💡 Improvement Suggestions" content={r.improvementSuggestions} color="blue" />
        <ResultSection title="✍️ Rewritten Bullet Points" content={r.rewrittenBulletPoints} color="purple" />
        <ResultSection title="📝 Generated Summary" content={r.generatedSummary} color="blue" />
        <ResultSection title="📊 Keyword Density Report" content={r.keywordDensityReport} color="purple" />
        <ResultSection title="⚠️ ATS Issues" content={r.atsIssues} color="red" />
        <ResultSection title="⚖️ Skill Weightage Report" content={r.skillWeightageReport} color="yellow" />

        <div className="bg-white rounded-xl border border-gray-200 p-4 space-y-3">
          <h3 className="font-semibold text-gray-700">Shortlist Decision</h3>
          <div className="flex gap-3">
            {["ACCEPT", "MAYBE", "REJECT"].map((d) => (
              <button key={d} onClick={() => setDecision(d)}
                className={`px-4 py-2 rounded-lg text-sm font-medium border transition ${
                  decision === d
                    ? d === "ACCEPT" ? "bg-green-600 text-white border-green-600"
                    : d === "MAYBE" ? "bg-yellow-500 text-white border-yellow-500"
                    : "bg-red-500 text-white border-red-500"
                    : "bg-white text-gray-600 border-gray-300 hover:bg-gray-50"
                }`}
              >
                {d}
              </button>
            ))}
          </div>
          <textarea rows={2} placeholder="Recruiter notes (optional)..."
            className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
            value={notes}
            onChange={(e) => setNotes(e.target.value)}
          />
          <button onClick={handleShortlist}
            className="w-full bg-gray-800 text-white py-2 rounded-lg text-sm hover:bg-gray-900 transition"
          >
            Save to Shortlist
          </button>
        </div>
      </div>
    </div>
  );
};

export default ResultPage;
