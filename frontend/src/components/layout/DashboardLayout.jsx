import Sidebar from "./Sidebar";
import Navbar from "./Navbar";

export default function DashboardLayout({ title, links, children }) {
  return (
    <div className="flex min-h-screen bg-gray-50">
      <Sidebar links={links} />
      <div className="flex-1 flex flex-col">
        <Navbar title={title} />
        <main className="flex-1 p-6">{children}</main>
      </div>
    </div>
  );
}
