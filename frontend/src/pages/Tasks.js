import { useEffect, useState } from 'react';
import axios from 'axios';

export default function Tasks({ workflowId }) {
  const [tasks, setTasks] = useState([]);

  useEffect(() => {
    axios
      .get(`http://localhost:8083/tasks/workflow/${workflowId}`)
      .then((res) => setTasks(res.data));
  }, [workflowId]);

  return (
    <div>
      <h3>Tasks</h3>
      <ul>
        {tasks.map((t) => (
          <li key={t.id}>
            {t.name} - {t.status}
          </li>
        ))}
      </ul>
    </div>
  );
}
