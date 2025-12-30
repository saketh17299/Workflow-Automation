import { useState } from 'react';
import axios from 'axios';
import { setToken } from '../api';

export default function Login() {
  const [username, setUsername] = useState('');
  const [password, setPassword] = useState('');

  const register = async () => {
    try {
      await axios.post('http://localhost:8081/auth/register', {
        username,
        password,
      });
      alert('User registered! Now you can login.');
    } catch (err) {
      alert(err.response?.data?.message || err.message);
    }
  };

  const login = async () => {
    try {
      const res = await axios.post('http://localhost:8081/auth/login', {
        username,
        password,
      });
      setToken(res.data.token);
      alert('Logged in!');
    } catch (err) {
      alert(err.response?.data?.message || err.message);
    }
  };

  return (
    <div>
      <h2>Login / Register</h2>
      <input
        placeholder="Username"
        onChange={(e) => setUsername(e.target.value)}
      />
      <input
        type="password"
        placeholder="Password"
        onChange={(e) => setPassword(e.target.value)}
      />
      <button onClick={register}>Register</button>
      <button onClick={login}>Login</button>
    </div>
  );
}
