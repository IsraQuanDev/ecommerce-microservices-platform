# 🛒 E-Commerce Microservices Platform

Plataforma distribuida de comercio electrónico desarrollada bajo arquitectura de microservicios utilizando Spring Boot, Spring Cloud Gateway, PostgreSQL, Vue.js y Docker Compose.

---

# 🚀 Arquitectura del Proyecto
![Arquitectura E-Commerce](arquitectura.PNG)


```text
Frontend Vue.js
       │
       ▼
API Gateway
(Spring Cloud Gateway)
       │
 ┌─────┴─────┐
 ▼           ▼
Product     Order
Service     Service
 ▼           ▼
PostgreSQL PostgreSQL
```

---

# 🧩 Tecnologías Utilizadas

## Backend
- Java 21
- Spring Boot 3
- Spring Cloud Gateway
- OpenFeign
- Spring Data JPA
- PostgreSQL
- Resilience4J Circuit Breaker
- Swagger / OpenAPI
- JUnit & Mockito

## Frontend
- Vue 3
- Vite
- Axios

## DevOps
- Docker
- Docker Compose
- Nginx

---

# 📦 Microservicios

## 🛍️ Product Service
Servicio encargado de la gestión del catálogo de productos.

### Funcionalidades
- Crear productos
- Consultar productos
- Buscar por categoría
- Actualizar inventario
- Eliminar productos

### Puerto
```text
8081
```

---

## 📑 Order Service
Servicio encargado de la gestión de pedidos y coordinación de compra.

### Funcionalidades
- Crear pedidos
- Validar stock
- Calcular total
- Descontar inventario
- Consultar pedidos
- Comunicación distribuida vía Feign

### Puerto
```text
8082
```

---

## 🌐 API Gateway
Punto único de entrada para toda la plataforma.

### Funcionalidades
- Routing centralizado
- Circuit Breaker
- Fallbacks
- Balanceo de acceso
- Exposición unificada de APIs

### Puerto
```text
8080
```

---

## 💻 Frontend Web
Aplicación cliente desarrollada con Vue.js.

### Funcionalidades
- Catálogo de productos
- Carrito de compras
- Confirmación de pedidos
- Consumo vía Gateway
- UI responsive

### Puerto
```text
3000
```

---

# 🔄 Flujo Principal

```text
Cliente Web
    │
    ▼
Frontend Vue.js
    │
    ▼
API Gateway
    │
    ▼
Order Service
    │
    ├── Consulta productos
    ├── Valida stock
    ├── Actualiza inventario
    ▼
Product Service
```

---

# ⚙️ Características Implementadas

✅ Arquitectura distribuida basada en microservicios  
✅ Comunicación HTTP entre servicios con OpenFeign  
✅ API Gateway centralizado  
✅ Circuit Breaker con Resilience4J  
✅ Manejo global de excepciones  
✅ Validaciones centralizadas  
✅ Swagger/OpenAPI Documentation  
✅ Frontend desacoplado  
✅ Dockerización completa  
✅ Docker Compose orchestration  
✅ PostgreSQL independiente por microservicio  
✅ Pruebas unitarias e integración  

---

# 📘 Swagger / OpenAPI

## Product Service
```text
http://localhost:8081/swagger-ui.html
```

## Order Service
```text
http://localhost:8082/swagger-ui.html
```

---

# 🌍 URLs Principales

| Servicio | URL |
|---|---|
| Frontend | http://localhost:3000 |
| Gateway | http://localhost:8080 |
| Product Service | http://localhost:8081 |
| Order Service | http://localhost:8082 |

---

# 🐳 Docker Compose

## Levantar toda la plataforma

```bash
docker compose up --build
```

---

# 🧪 Evidencias del Flujo Principal

## Crear Producto

```bash
curl -X POST http://localhost:8080/api/products \
-H "Content-Type: application/json" \
-d '{
  "name":"Laptop Gamer",
  "description":"RTX 4070",
  "category":"Electronics",
  "price":25000,
  "stock":10
}'
```

---

## Consultar Productos

```bash
curl http://localhost:8080/api/products
```

---

## Crear Pedido

```bash
curl -X POST http://localhost:8080/api/orders \
-H "Content-Type: application/json" \
-d '{
  "customerName":"Israel Mesillas",
  "customerEmail":"israel@test.com",
  "items":[
    {
      "productId":1,
      "quantity":1
    }
  ]
}'
```

---

# 📸 Evidencias Incluidas

✅ Frontend funcionando  
✅ Docker Compose ejecutando contenedores  
✅ Swagger Product Service  
✅ Swagger Order Service  
✅ Evidencias Postman  
✅ Flujo completo de pedidos  
✅ Actualización automática de stock  

---

# 📂 Estructura del Proyecto

```text
Reto4/
├── product-service/
├── order-service/
├── api-gateway/
├── ecommerce-frontend/
├── docker-compose.yml
└── README.md
```

---

# 🧪 Testing

## Unit Testing
- ProductServiceTest
- OrderServiceTest

## Integration Testing
- ProductControllerIntegrationTest
- OrderControllerIntegrationTest

---

# 📌 Autor

## Israel Mesillas

### GitHub
https://github.com/IsraQuanDev

### LinkedIn
www.linkedin.com/in/israel-mecillas

---

# 🚀 Proyecto desarrollado bajo enfoque de arquitectura distribuida moderna para plataformas E-Commerce empresariales.
