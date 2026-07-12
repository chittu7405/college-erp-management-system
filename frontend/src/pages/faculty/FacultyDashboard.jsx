import { useEffect, useState } from "react";
import DashboardLayout from "../../components/layout/DashboardLayout";
import Card from "../../components/Card";
import { facultyApi } from "../../api/endpoints";
import { toast } from "react-toastify";

const links = [
  { to: "/faculty", label: "Dashboard" },
];

export default function FacultyDashboard() {
  const [profile, setProfile] = useState(null);

  useEffect(() => {
    (async () => {
      try {
        const { data } = await facultyApi.getMyProfile();
        setProfile(data.data);
      } catch {
        toast.error("Failed to load profile");
      }
    })();
  }, []);

  return (
    <DashboardLayout title="Faculty Dashboard" links={links}>
      {profile ? (
        <>
          <div className="grid grid-cols-1 sm:grid-cols-3 gap-4 mb-6">
            <Card title="Employee ID" value={profile.employeeId} />
            <Card title="Designation" value={profile.designation || "-"} />
            <Card title="Department" value={profile.departmentName || "-"} />
          </div>
          <div className="bg-white border border-black/10 rounded-xl p-5">
            <h2 className="font-medium mb-3">Profile</h2>
            <p><span className="text-black/50">Name: </span>{profile.fullName}</p>
            <p><span className="text-black/50">Email: </span>{profile.email}</p>
            <p><span className="text-black/50">Qualification: </span>{profile.qualification || "-"}</p>
            <p><span className="text-black/50">Phone: </span>{profile.phone || "-"}</p>
          </div>
        </>
      ) : (
        <p className="text-black/50">Loading...</p>
      )}
    </DashboardLayout>
  );
}
