# CRUD de usuarios - Angular + Spring Boot + MySQL

## 1. Backend
Abre una terminal en `backend` y ejecuta:

```bash
./mvnw spring-boot:run
```

En Windows:

```bash
mvnw.cmd spring-boot:run
```

## 2. Frontend
Abre otra terminal en `frontend` y ejecuta:

```bash
npm install
npm start
```

La aplicación abre en:

- Frontend: `http://localhost:4200`
- Backend: `http://localhost:8080/api/users`

## 3. Base de datos
El backend está configurado para MySQL con estas propiedades:

- Base de datos: `fullstack_users_crud`
- Usuario: `root`
- Contraseña: `admin`

Si en tu computador MySQL usa otra contraseña, cambia esta línea en:

`backend/src/main/resources/application.properties`

```properties
spring.datasource.password=admin
```
