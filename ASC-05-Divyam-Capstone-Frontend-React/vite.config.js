import { defineConfig } from 'vite';
import react from '@vitejs/plugin-react';

// https://vitejs.dev/config/
export default defineConfig({
  plugins: [react()],
  server: {
    proxy: {
      // All API-related requests are forwarded to your single API Gateway
      '/auth': {
        target: 'http://localhost:2132',
        changeOrigin: true,
        secure: false,
      },
      '/teams': {
        target: 'http://localhost:2132',
        changeOrigin: true,
        secure: false,
      },
      '/players': {
        target: 'http://localhost:2132',
        changeOrigin: true,
        secure: false,
      },
      '/matches': {
        target: 'http://localhost:2132',
        changeOrigin: true,
        secure: false,
      },
      '/tournaments': {
        target: 'http://localhost:2132',
        changeOrigin: true,
        secure: false,
      },
      '/tickets': {
        target: 'http://localhost:2132',
        changeOrigin: true,
        secure: false,
      },
    },
  },
});