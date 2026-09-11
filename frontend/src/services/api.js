import axios from 'axios';

// 1. Definimos la URL: usa la variable de entorno de Docker, o localhost si estás en desarrollo local
const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

// 2. Creamos la instancia de axios UNA SOLA VEZ
const api = axios.create({
    baseURL: API_URL,
    headers: {
        'Content-Type': 'application/json',
    },
});

// 3. Servicio para obtener las delegaciones
export const delegacionService = {
    obtenerTodas: async () => {
        const response = await api.get('/delegaciones');
        return response.data;
    },
};

// 4. Servicio para generar oficios
export const oficioService = {
    generar: async (datos) => {
        const response = await api.post('/oficios/generar', datos, {
            responseType: 'blob', // Importante para descargar archivos Word
        });
        return response;
    },
};

export default api;