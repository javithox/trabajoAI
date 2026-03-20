FROM node:21
LABEL authors="VA-Alumno"

WORKDIR /app
COPY package*.json ./
RUN npm install

COPY . .

EXPOSE 10000

CMD ["npm", "start"]