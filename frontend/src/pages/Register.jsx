import { useForm } from "react-hook-form";
import { useNavigate, Link } from "react-router-dom";
import { toast } from "react-toastify";
import { useAuth } from "../context/AuthContext";

export default function Register() {
  const { register, handleSubmit, formState: { errors, isSubmitting } } = useForm();
  const { register: registerUser } = useAuth();
  const navigate = useNavigate();

  const onSubmit = async (formData) => {
    try {
      await registerUser(formData);
      toast.success("Account created! Please sign in.");
      navigate("/login");
    } catch (err) {
      toast.error(err.response?.data?.message || "Registration failed");
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-black px-4">
      <form
        onSubmit={handleSubmit(onSubmit)}
        className="bg-white text-black w-full max-w-sm p-8 rounded-xl border border-black/10 shadow-lg space-y-4"
      >
        <div>
          <h1 className="text-2xl font-semibold">Create Account</h1>
          <p className="text-sm text-black/50 mt-1">Register a new user</p>
        </div>

        <input
          {...register("fullName", { required: true })}
          placeholder="Full Name"
          className="w-full border border-black/20 rounded-md px-3 py-2"
        />
        {errors.fullName && <p className="text-xs text-red-600">Full name is required</p>}

        <input
          {...register("email", { required: true })}
          type="email"
          placeholder="Email"
          className="w-full border border-black/20 rounded-md px-3 py-2"
        />
        {errors.email && <p className="text-xs text-red-600">Email is required</p>}

        <input
          {...register("password", { required: true, minLength: 8 })}
          type="password"
          placeholder="Password (min 8 characters)"
          className="w-full border border-black/20 rounded-md px-3 py-2"
        />
        {errors.password && <p className="text-xs text-red-600">Password must be at least 8 characters</p>}

        <select
          {...register("role", { required: true })}
          className="w-full border border-black/20 rounded-md px-3 py-2"
          defaultValue=""
        >
          <option value="" disabled>Select Role</option>
          <option value="STUDENT">Student</option>
          <option value="FACULTY">Faculty</option>
          <option value="ADMIN">Admin</option>
        </select>
        {errors.role && <p className="text-xs text-red-600">Role is required</p>}

        <button
          type="submit"
          disabled={isSubmitting}
          className="w-full bg-black text-white rounded-md py-2 font-medium hover:bg-black/85 transition disabled:opacity-50"
        >
          {isSubmitting ? "Creating..." : "Register"}
        </button>

        <p className="text-sm text-center text-black/60">
          Already have an account? <Link to="/login" className="underline">Sign in</Link>
        </p>
      </form>
    </div>
  );
}
