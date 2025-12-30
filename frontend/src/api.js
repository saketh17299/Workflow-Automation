// src/api.js
import axios from 'axios';

export const api = axios.create({
  baseURL: 'http://localhost:8082', // must match worker-service
});

export const setToken = (token) => {
  api.defaults.headers.common['Authorization'] = `Bearer ${token}`;
};
