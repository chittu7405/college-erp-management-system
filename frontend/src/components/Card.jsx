export default function Card({ title, value, subtitle }) {
  return (
    <div className="bg-white border border-black/10 rounded-xl p-5 shadow-sm">
      <p className="text-sm text-black/50">{title}</p>
      <p className="text-3xl font-semibold mt-1">{value}</p>
      {subtitle && <p className="text-xs text-black/40 mt-1">{subtitle}</p>}
    </div>
  );
}
