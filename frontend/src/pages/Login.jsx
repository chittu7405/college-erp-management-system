import { useForm } from "react-hook-form";
import { useNavigate, Link } from "react-router-dom";
import { toast } from "react-toastify";
import { useAuth } from "../context/AuthContext";

const ROLE_ROUTES = {
  SUPER_ADMIN: "/admin",
  ADMIN: "/admin",
  STUDENT: "/student",
  FACULTY: "/faculty",
};

export default function Login() {
  const { register, handleSubmit, formState: { errors, isSubmitting } } = useForm();
  const { login } = useAuth();
  const navigate = useNavigate();

  const onSubmit = async (formData) => {
    try {
      const user = await login(formData.email, formData.password);
      toast.success("Welcome back!");
      navigate(ROLE_ROUTES[user.role] || "/login");
    } catch (err) {
      toast.error(err.response?.data?.message || "Invalid email or password");
    }
  };

  return (
    <div className="min-h-screen flex items-center justify-center bg-black px-4">
      <form
        onSubmit={handleSubmit(onSubmit)}
        className="bg-white text-black w-full max-w-sm p-8 rounded-xl border border-black/10 shadow-lg space-y-5"
      >
        <div>
          <h1 className="text-2xl font-semibold">College ERP</h1>
          <p className="text-sm text-black/50 mt-1">Sign in to your account</p>
        </div>

        <div>
          <input
            {...register("email", { required: true })}
            type="email"
            placeholder="Email"
            className="w-full border border-black/20 rounded-md px-3 py-2 focus:outline-none focus:ring-2 focus:ring-black"
          />
          {errors.email && <p className="text-xs text-red-600 mt-1">Email is required</p>}
        </div>

        <div>
          <input
            {...register("password", { required: true })}
            type="password"
            placeholder="Password"
            className="w-full border border-black/20 rounded-md px-3 py-2 focus:outline-none focus:ring-2 focus:ring-black"
          />
          {errors.password && <p className="text-xs text-red-600 mt-1">Password is required</p>}
        </div>

        <button
          type="submit"
          disabled={isSubmitting}
          className="w-full bg-black text-white rounded-md py-2 font-medium hover:bg-black/85 transition disabled:opacity-50"
        >
          {isSubmitting ? "Signing in..." : "Sign In"}
        </button>

        <p className="text-xs text-center text-black/50">
          Default admin login: <span className="font-mono">admin@college-erp.com / Admin@123</span>
        </p>

        <p className="text-sm text-center text-black/60">
          New here? <Link to="/register" className="underline">Create an account</Link>
        </p>
      </form>
    </div>
  );
}
