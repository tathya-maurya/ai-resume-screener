import { useState } from "react";
import api from "../api/axios";
import toast from "react-hot-toast";
import { Upload } from "lucide-react";
import Loader from "../components/Loader";

const UploadResumePage = () => {
  const [file, setFile] = useState(null);
  const [form, setForm] = useState({ candidateName: "", candidateEmail: "", candidatePhone: "" });
  const [loading, setLoading] = useState(false);
  const [uploaded, setUploaded] = useState(null);

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!file) return toast.error("Please select a PDF file");
    setLoading(true);
    try {
      const formData = new FormData();
      formData.append("file", file);
      formData.append("candidateName", form.candidateName);
      formData.append("candidateEmail", form.candidateEmail);
      formData.append("candidatePhone", form.candidatePhone);

      const { data } = await api.post("/resumes/upload", formData, {
        headers: { "Content-Type": "multipart/form-data" },
      });
      setUploaded(data);
      toast.success("Resume uploaded successfully!");
    } catch (err) {
      toast.error(err.response?.data?.message || "Upload failed");
    } finally {
      setLoading(false);
    }
  };

  return (
    <div className="max-w-xl mx-auto px-6 py-10">
      <h1 className="text-2xl font-bold text-gray-800 mb-6">Upload Resume</h1>
      <div className="bg-white rounded-2xl border border-gray-200 p-6">
        <form onSubmit={handleSubmit} className="space-y-4">
          <div>
            <label className="text-sm text-gray-600 mb-1 block">Candidate Name *</label>
            <input type="text" required
              className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
              value={form.candidateName}
              onChange={(e) => setForm({ ...form, candidateName: e.target.value })}
            />
          </div>
          <div>
            <label className="text-sm text-gray-600 mb-1 block">Candidate Email</label>
            <input type="email"
              className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
              value={form.candidateEmail}
              onChange={(e) => setForm({ ...form, candidateEmail: e.target.value })}
            />
          </div>
          <div>
            <label className="text-sm text-gray-600 mb-1 block">Candidate Phone</label>
            <input type="text"
              className="w-full border border-gray-300 rounded-lg px-4 py-2 text-sm focus:outline-none focus:ring-2 focus:ring-blue-400"
              value={form.candidatePhone}
              onChange={(e) => setForm({ ...form, candidatePhone: e.target.value })}
            />
          </div>
          <div>
            <label className="text-sm text-gray-600 mb-1 block">Resume PDF *</label>
            <div className="border-2 border-dashed border-gray-300 rounded-lg p-6 text-center hover:border-blue-400 transition cursor-pointer"
              onClick={() => document.getElementById("fileInput").click()}
            >
              <Upload size={24} className="mx-auto text-gray-400 mb-2" />
              <p className="text-sm text-gray-500">
                {file ? file.name : "Click to upload PDF (max 10MB)"}
              </p>
              <input id="fileInput" type="file" accept=".pdf" className="hidden"
                onChange={(e) => setFile(e.target.files[0])}
              />
            </div>
          </div>
          {loading ? <Loader text="Uploading and extracting text..." /> : (
            <button type="submit"
              className="w-full bg-blue-600 text-white py-2 rounded-lg font-medium hover:bg-blue-700 transition"
            >
              Upload Resume
            </button>
          )}
        </form>

        {uploaded && (
          <div className="mt-6 p-4 bg-green-50 border border-green-200 rounded-lg text-sm text-green-700">
            ✅ Resume uploaded! ID: <strong>{uploaded.id}</strong> — {uploaded.candidateName}
          </div>
        )}
      </div>
    </div>
  );
};

export default UploadResumePage;
