// src/axiosConfig.js

import axios from 'axios';

// Create an instance of Axios
const api = axios.create({
  // Your Vite proxy is set up to forward requests starting with '/api'
  // to your backend API Gateway.
  baseURL: '/', 
  headers: {
    'Content-Type': 'application/json',
  },
});

/*
  OPTIONAL: You can add interceptors here for handling tokens, errors, etc.
  For example, to automatically add an auth token to every request:

  api.interceptors.request.use(config => {
    const token = localStorage.getItem('authToken');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  });
*/

export default api;