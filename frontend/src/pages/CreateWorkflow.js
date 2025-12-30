import { api } from '../api';
import { useState } from 'react';

export default function CreateWorkflow() {
  const [name, setName] = useState('');

  const create = async () => {
    await api.post('/workflows', { name });
    alert('Workflow created!');
  };

  return (
    <div>
      <input
        placeholder="Workflow Name"
        onChange={(e) => setName(e.target.value)}
      />
      <button onClick={create}>Create Workflow</button>
    </div>
  );
}
