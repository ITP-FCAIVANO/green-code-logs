import React, { useEffect, useState } from "react";
import axios from "axios";

function LogDashboard() {
  const [logs, setLogs] = useState([]);
  const [filterLevel, setFilterLevel] = useState("");
  const [search, setSearch] = useState("");

  useEffect(() => {
    const fetchLogs = async () => {
      try {
        const response = await axios.get("/api/logs");
        setLogs(response.data);
      } catch (error) {
        console.error("Error fetching log data:", error);
      }
    };

    fetchLogs();
  }, []);

  const filteredLogs = logs.filter((log) => {
    const matchesLevel = filterLevel ? log.logLevel === filterLevel : true;
    const matchesSearch = log.message
      .toLowerCase()
      .includes(search.toLowerCase());
    return matchesLevel && matchesSearch;
  });

  return (
    <div>
      <h2>Logs Dashboard</h2>
      <div style={{ marginBottom: "1em" }}>
        <label>
          Nivel:&nbsp;
          <select
            value={filterLevel}
            onChange={(e) => setFilterLevel(e.target.value)}
          >
            <option value="">Todos</option>
            <option value="INFO">INFO</option>
            <option value="ERROR">ERROR</option>
            <option value="DEBUG">DEBUG</option>
          </select>
        </label>
        &nbsp;&nbsp;
        <label>
          Buscar mensaje:&nbsp;
          <input
            type="text"
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            placeholder="Buscar..."
          />
        </label>
      </div>
      <table border="1" cellPadding="5" cellSpacing="0">
        <thead>
          <tr>
            <th>Timestamp</th>
            <th>Nivel</th>
            <th>Source</th>
            <th>Mensaje</th>
          </tr>
        </thead>
        <tbody>
          {filteredLogs.map((log) => (
            <tr key={log.id}>
              <td>{log.timestamp}</td>
              <td>{log.logLevel}</td>
              <td>{log.source}</td>
              <td>{log.message}</td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}

export default LogDashboard;