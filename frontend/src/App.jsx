import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom";
import { Toaster } from "react-hot-toast";
import { AuthProvider } from "./context/AuthContext";
import ProtectedRoute from "./components/ProtectedRoute";
import Navbar from "./components/Navbar";

import LoginPage from "./pages/LoginPage";
import RegisterPage from "./pages/RegisterPage";
import DashboardPage from "./pages/DashboardPage";
import UploadResumePage from "./pages/UploadResumePage";
import JobDescriptionPage from "./pages/JobDescriptionPage";
import ScreeningPage from "./pages/ScreeningPage";
import ResultPage from "./pages/ResultPage";
import HistoryPage from "./pages/HistoryPage";
import ShortlistPage from "./pages/ShortlistPage";

const Layout = ({ children }) => (
 <>
   <Navbar />
   <main>{children}</main>
 </>
);

function App() {
 return (
   <AuthProvider>
     <BrowserRouter>
       <Toaster position="top-right" />
       <Routes>
         <Route path="/" element={<Navigate to="/dashboard" />} />
         <Route path="/login" element={<LoginPage />} />
         <Route path="/register" element={<RegisterPage />} />
         <Route path="/dashboard" element={<ProtectedRoute><Layout><DashboardPage /></Layout></ProtectedRoute>} />
         <Route path="/upload" element={<ProtectedRoute><Layout><UploadResumePage /></Layout></ProtectedRoute>} />
         <Route path="/jd" element={<ProtectedRoute><Layout><JobDescriptionPage /></Layout></ProtectedRoute>} />
         <Route path="/screen" element={<ProtectedRoute><Layout><ScreeningPage /></Layout></ProtectedRoute>} />
         <Route path="/result" element={<ProtectedRoute><Layout><ResultPage /></Layout></ProtectedRoute>} />
         <Route path="/history" element={<ProtectedRoute><Layout><HistoryPage /></Layout></ProtectedRoute>} />
         <Route path="/shortlist" element={<ProtectedRoute><Layout><ShortlistPage /></Layout></ProtectedRoute>} />
       </Routes>
     </BrowserRouter>
   </AuthProvider>
 );
}

export default App;
