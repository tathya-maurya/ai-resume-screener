const ResultSection = ({ title, content, color = "blue" }) => {
  const colors = {
    blue: "border-blue-400 bg-blue-50",
    green: "border-green-400 bg-green-50",
    red: "border-red-400 bg-red-50",
    yellow: "border-yellow-400 bg-yellow-50",
    purple: "border-purple-400 bg-purple-50",
  };

  if (!content) return null;

  return (
    <div className={`rounded-lg border-l-4 p-4 ${colors[color]}`}>
      <h3 className="font-semibold text-gray-700 mb-2">{title}</h3>
      <p className="text-gray-600 text-sm whitespace-pre-wrap">{content}</p>
    </div>
  );
};

export default ResultSection;
