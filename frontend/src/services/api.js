import axios from 'axios';

// Configuración base de Axios
const api = axios.create({
    baseURL: 'http://localhost:8080/api',
    headers: {
        'Content-Type': 'application/json',
    },
});

// Servicio para obtener las delegaciones
export const delegacionService = {
    obtenerTodas: async () => {
        const response = await api.get('/delegaciones');
        return response.data;
    },
};

// Servicio para generar oficios
export const oficioService = {
    generar: async (datos) => {
        const response = await api.post('/oficios/generar', datos, {
            responseType: 'blob', // Importante para descargar archivos
        });
        return response;
    },
};

export default api;