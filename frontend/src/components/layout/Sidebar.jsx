import { Link, useLocation } from "react-router-dom";

export default function Sidebar({ links }) {
  const location = useLocation();

  return (
    <aside className="w-64 min-h-screen bg-black text-white p-6 flex flex-col">
      <h2 className="text-xl font-bold mb-10 tracking-tight">College ERP</h2>
      <nav className="space-y-1 flex-1">
        {links.map((l) => {
          const active = location.pathname === l.to;
          return (
            <Link
              key={l.to}
              to={l.to}
              className={`block px-3 py-2 rounded-md text-sm transition ${
                active ? "bg-white text-black font-medium" : "hover:bg-white/10"
              }`}
            >
              {l.label}
            </Link>
          );
        })}
      </nav>
      <p className="text-xs text-white/40 pt-6 border-t border-white/10">
        College ERP &copy; {new Date().getFullYear()}
      </p>
    </aside>
  );
}
