import { api } from '../api';
import { useEffect, useState } from 'react';

export default function Workflows() {
  const [workflows, setWorkflows] = useState([]);

  useEffect(() => {
    api.get('/workflows').then((res) => setWorkflows(res.data));
  }, []);

  return (
    <div>
      <h2>Workflows</h2>
      <ul>
        {workflows.map((w) => (
          <li key={w.id}>
            {w.name} - {w.status}
          </li>
        ))}
      </ul>
    </div>
  );
}
