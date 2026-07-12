import { Link } from "react-router-dom";

function ErrorPage({ code, message }) {
  return (
    <div className="min-h-screen flex flex-col items-center justify-center bg-black text-white gap-4">
      <h1 className="text-6xl font-bold">{code}</h1>
      <p className="text-white/60">{message}</p>
      <Link to="/login" className="mt-4 border border-white rounded-md px-4 py-2 hover:bg-white hover:text-black transition">
        Back to Login
      </Link>
    </div>
  );
}

export function NotFound() {
  return <ErrorPage code={404} message="Page not found" />;
}

export function Forbidden() {
  return <ErrorPage code={403} message="You don't have permission to view this page" />;
}

export function ServerError() {
  return <ErrorPage code={500} message="Something went wrong on our end" />;
}
