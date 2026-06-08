const ScoreCard = ({ score, verdict }) => {
  const color =
    verdict === "FIT" ? "text-green-600" :
    verdict === "MAYBE" ? "text-yellow-500" : "text-red-500";

  const bg =
    verdict === "FIT" ? "bg-green-50 border-green-200" :
    verdict === "MAYBE" ? "bg-yellow-50 border-yellow-200" : "bg-red-50 border-red-200";

  return (
    <div className={`rounded-xl border-2 p-6 flex flex-col items-center gap-2 ${bg}`}>
      <span className="text-gray-500 text-sm font-medium uppercase tracking-wide">Match Score</span>
      <span className={`text-6xl font-bold ${color}`}>{score}</span>
      <span className={`text-lg font-semibold ${color}`}>{verdict}</span>
    </div>
  );
};

export default ScoreCard;
