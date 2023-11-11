FROM node:16-alpine as build-stage
WORKDIR /app
COPY package*.json ./
RUN yarn install --ignore-engines
COPY .. .
RUN npm run build

# Stage 2: Serve the angular app with Nginx
FROM nginx:alpine
COPY --from=build-stage /app/dist/easy-station-front /usr/share/nginx/html
COPY nginx.conf /etc/nginx/conf.d/default.conf
#COPY ./ssl /etc/nginx/ssl
