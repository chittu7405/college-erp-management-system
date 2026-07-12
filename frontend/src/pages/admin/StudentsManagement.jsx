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
  { key: "rollNumber", label: "Roll No" },
  { key: "fullName", label: "Name" },
  { key: "email", label: "Email" },
  { key: "branch", label: "Branch" },
  { key: "semester", label: "Semester" },
];

export default function StudentsManagement() {
  const [students, setStudents] = useState([]);
  const [loading, setLoading] = useState(true);
  const [showForm, setShowForm] = useState(false);
  const { register, handleSubmit, reset, formState: { isSubmitting } } = useForm();

  const loadStudents = async () => {
    setLoading(true);
    try {
      const { data } = await adminApi.listStudents(0, 50);
      setStudents(data.data.content ?? []);
    } catch (e) {
      toast.error("Failed to load students");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => { loadStudents(); }, []);

  const onCreate = async (formData) => {
    try {
      await adminApi.createStudent({
        ...formData,
        semester: Number(formData.semester),
        admissionYear: Number(formData.admissionYear),
      });
      toast.success("Student created");
      reset();
      setShowForm(false);
      loadStudents();
    } catch (err) {
      toast.error(err.response?.data?.message || "Failed to create student");
    }
  };

  const onDelete = async (row) => {
    if (!window.confirm(`Delete student ${row.fullName}?`)) return;
    try {
      await adminApi.deleteStudent(row.id);
      toast.success("Student deleted");
      loadStudents();
    } catch {
      toast.error("Failed to delete student");
    }
  };

  return (
    <DashboardLayout title="Manage Students" links={links}>
      <div className="flex justify-between items-center mb-4">
        <h2 className="text-lg font-medium">Students</h2>
        <button
          onClick={() => setShowForm((s) => !s)}
          className="bg-black text-white rounded-md px-4 py-2 text-sm hover:bg-black/85"
        >
          {showForm ? "Cancel" : "+ Add Student"}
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
          <input {...register("rollNumber", { required: true })} placeholder="Roll Number" className="border rounded-md px-3 py-2" />
          <input {...register("branch")} placeholder="Branch (e.g. CSE)" className="border rounded-md px-3 py-2" />
          <input {...register("semester")} type="number" placeholder="Semester" className="border rounded-md px-3 py-2" />
          <input {...register("admissionYear")} type="number" placeholder="Admission Year" className="border rounded-md px-3 py-2" />
          <input {...register("phone")} placeholder="Phone" className="border rounded-md px-3 py-2" />
          <button
            type="submit"
            disabled={isSubmitting}
            className="sm:col-span-2 bg-black text-white rounded-md py-2 hover:bg-black/85 disabled:opacity-50"
          >
            {isSubmitting ? "Saving..." : "Save Student"}
          </button>
        </form>
      )}

      {loading ? (
        <p className="text-black/50">Loading...</p>
      ) : (
        <Table columns={columns} data={students} onDelete={onDelete} />
      )}
    </DashboardLayout>
  );
}
