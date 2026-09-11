# frontend/Dockerfile

# ETAPA 1: Construir la app de React
FROM node:20-alpine AS build
WORKDIR /app
COPY package*.json ./
RUN npm install
COPY . .
RUN npm run build

# ETAPA 2: Servir los archivos estáticos con Nginx
FROM nginx:alpine
# Copiamos los archivos generados por React a la carpeta de Nginx
COPY --from=build /app/dist /usr/share/nginx/html
# Copiamos nuestra configuración personalizada de Nginx (la crearemos abajo)
COPY nginx.conf /etc/nginx/conf.d/default.conf
EXPOSE 80
CMD ["nginx", "-g", "daemon off;"]