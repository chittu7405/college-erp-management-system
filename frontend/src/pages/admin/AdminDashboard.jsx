import { useEffect, useState } from "react";
import DashboardLayout from "../../components/layout/DashboardLayout";
import Card from "../../components/Card";
import { adminApi } from "../../api/endpoints";

const links = [
  { to: "/admin", label: "Dashboard" },
  { to: "/admin/students", label: "Students" },
  { to: "/admin/faculty", label: "Faculty" },
];

export default function AdminDashboard() {
  const [stats, setStats] = useState({ students: 0, faculty: 0, departments: 0 });
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    (async () => {
      try {
        const [studentsRes, facultyRes, deptRes] = await Promise.all([
          adminApi.listStudents(0, 1),
          adminApi.listFaculty(),
          adminApi.listDepartments(),
        ]);
        setStats({
          students: studentsRes.data.data.totalElements ?? 0,
          faculty: facultyRes.data.data.length ?? 0,
          departments: deptRes.data.data.length ?? 0,
        });
      } catch (e) {
        console.error(e);
      } finally {
        setLoading(false);
      }
    })();
  }, []);

  return (
    <DashboardLayout title="Admin Dashboard" links={links}>
      <div className="grid grid-cols-1 sm:grid-cols-3 gap-4">
        <Card title="Total Students" value={loading ? "…" : stats.students} />
        <Card title="Total Faculty" value={loading ? "…" : stats.faculty} />
        <Card title="Departments" value={loading ? "…" : stats.departments} />
      </div>
    </DashboardLayout>
  );
}
