export default function Table({ columns, data, onEdit, onDelete }) {
  return (
    <div className="overflow-x-auto bg-white border border-black/10 rounded-xl">
      <table className="w-full text-sm text-left">
        <thead className="bg-black text-white">
          <tr>
            {columns.map((col) => (
              <th key={col.key} className="px-4 py-3 font-medium">{col.label}</th>
            ))}
            {(onEdit || onDelete) && <th className="px-4 py-3">Actions</th>}
          </tr>
        </thead>
        <tbody>
          {data.length === 0 && (
            <tr>
              <td colSpan={columns.length + 1} className="px-4 py-6 text-center text-black/40">
                No records found
              </td>
            </tr>
          )}
          {data.map((row, idx) => (
            <tr key={row.id ?? idx} className="border-t border-black/5 hover:bg-black/5">
              {columns.map((col) => (
                <td key={col.key} className="px-4 py-3">{row[col.key]}</td>
              ))}
              {(onEdit || onDelete) && (
                <td className="px-4 py-3 space-x-2">
                  {onEdit && (
                    <button onClick={() => onEdit(row)} className="text-blue-600 hover:underline">Edit</button>
                  )}
                  {onDelete && (
                    <button onClick={() => onDelete(row)} className="text-red-600 hover:underline">Delete</button>
                  )}
                </td>
              )}
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
