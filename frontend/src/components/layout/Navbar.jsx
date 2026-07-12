import { useAuth } from "../../context/AuthContext";
import { useNavigate } from "react-router-dom";

export default function Navbar({ title }) {
  const { user, logout } = useAuth();
  const navigate = useNavigate();

  const handleLogout = () => {
    logout();
    navigate("/login");
  };

  return (
    <header className="h-16 bg-white border-b border-black/10 flex items-center justify-between px-6">
      <h1 className="text-lg font-semibold text-black">{title}</h1>
      <div className="flex items-center gap-4">
        <span className="text-sm text-black/60">{user?.email}</span>
        <button
          onClick={handleLogout}
          className="text-sm border border-black rounded-md px-3 py-1.5 hover:bg-black hover:text-white transition"
        >
          Logout
        </button>
      </div>
    </header>
  );
}
