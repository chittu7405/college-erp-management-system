import { useEffect, useState } from "react";
import { useForm } from "react-hook-form";
import { toast } from "react-toastify";
import DashboardLayout from "../../components/layout/DashboardLayout";
import Table from "../../components/Table";
import { adminApi } from "../../api/endpoints";

const links = [
  { to: "/admin", label: "Dashboard" },
  { to: "/admin/students", label: "Students" },
  { to: "/admin/faculty", label: "Faculty" },
];

const columns = [
  { key: "employeeId", label: "Employee ID" },
  { key: "fullName", label: "Name" },
  { key: "email", label: "Email" },
  { key: "designation", label: "Designation" },
];

export default function FacultyManagement() {
  const [faculty, setFaculty] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const { register, handleSubmit, reset, formState: { isSubmitting } } = useForm();

  const loadFaculty = async () => {
    setLoading(true);
    try {
      const { data } = await adminApi.listFaculty();
      setFaculty(data.data ?? []);
    } catch {
      toast.error("Failed to load faculty");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { loadFaculty(); }, []);

  const onCreate = async (formData) => {
    try {
      await adminApi.createFaculty(formData);
      toast.success("Faculty created");
      reset();
      setShowForm(false);
      loadFaculty();
    } catch (err) {
      toast.error(err.response?.data?.message || "Failed to create faculty");
    }
  };

  const onDelete = async (row) => {
    if (!window.confirm(`Delete faculty ${row.fullName}?`)) return;
    try {
      await adminApi.deleteFaculty(row.id);
      toast.success("Faculty deleted");
      loadFaculty();
    } catch {
      toast.error("Failed to delete faculty");
    }
  };

  return (
    <DashboardLayout title="Manage Faculty" links={links}>
      <div className="flex justify-between items-center mb-4">
        <h2 className="text-lg font-medium">Faculty</h2>
        <button
          onClick={() => setShowForm((s) => !s)}
          className="bg-black text-white rounded-md px-4 py-2 text-sm hover:bg-black/85"
        >
          {showForm ? "Cancel" : "+ Add Faculty"}
        </button>
      </div>

      {showForm && (
        <form
          onSubmit={handleSubmit(onCreate)}
          className="bg-white border border-black/10 rounded-xl p-5 mb-6 grid grid-cols-1 sm:grid-cols-2 gap-3"
        >
          <input {...register("fullName", { required: true })} placeholder="Full Name" className="border rounded-md px-3 py-2" />
          <input {...register("email", { required: true })} type="email" placeholder="Email" className="border rounded-md px-3 py-2" />
          <input {...register("password", { required: true })} type="password" placeholder="Password" className="border rounded-md px-3 py-2" />
          <input {...register("employeeId", { required: true })} placeholder="Employee ID" className="border rounded-md px-3 py-2" />
          <input {...register("designation")} placeholder="Designation" className="border rounded-md px-3 py-2" />
          <input {...register("qualification")} placeholder="Qualification" className="border rounded-md px-3 py-2" />
          <input {...register("phone")} placeholder="Phone" className="border rounded-md px-3 py-2" />
          <button
            type="submit"
            disabled={isSubmitting}
            className="sm:col-span-2 bg-black text-white rounded-md py-2 hover:bg-black/85 disabled:opacity-50"
          >
            {isSubmitting ? "Saving..." : "Save Faculty"}
          </button>
        </form>
      )}

      {loading ? (
        <p className="text-black/50">Loading...</p>
      ) : (
        <Table columns={columns} data={faculty} onDelete={onDelete} />
      )}
    </DashboardLayout>
  );
}
