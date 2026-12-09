# Microservices
 

 
## Microservices
 
| Service          | Port | Description                                              |
|------------------|------|----------------------------------------------------------|
| Customer Service | 8080 | Manages customer information using MongoDB.              |
| Order Service    | 8081 | Manages customer orders using MySQL.                     |
| Payment Service  | 8082 | Manages payments using MySQL.                            |
| API Gateway      | 8083 | Provides a single entry point to the services.           |
| AI Service       | 8084 | Answers questions using database information and Ollama. |
| Eureka Server    | 8761 | Handles service discovery and registration.              |
| Config Server    | 8888 | Provides centralized configuration.                      |
 
## Architecture
 
```Config Server (8888) ◄── https://github.com/WengelleY/microservices-config.git(microservices-config)
```
 
## Service Communication
 
- **Order Service → Customer Service:** verifies that the customer exists before creating an order.
- **Payment Service → Order Service:** verifies that the order exists before creating a payment.
- **API Gateway:** routes incoming requests to the correct microservice.
- **Eureka Server:** lets services register and discover each other by name instead of hard-coded URLs.
- **Config Server:** retrieves each service's configuration from a separate GitHub repository.
- **AI Service:** retrieves customer, order, and payment information from the services and uses Ollama to answer questions based on that information.
 
 
## API Endpoints
 
The services can be accessed  through the API Gateway.
 
 
### Through the API Gateway
 
| Resource     | URL                                                    |
|--------------|--------------------------------------------------------|
| Customers    | http://localhost:8083/customer-service/api/customers   |
| Orders       | http://localhost:8083/order-service/api/orders         |
| Payments     | http://localhost:8083/payment-service/api/payments     |
| AI Questions | http://localhost:8083/ai-service/api/ai/ask            |
 
## AI Service
 
The AI Service uses **Ollama** with the **Llama 3.2** model. It retrieves information from the Customer, Order, and Payment services and answers questions based only on the retrieved data.
 

## Testing
 
Postman was used to test:
 
- The APIs of each service
- Service-to-service communication
- Payment creation
- API Gateway routing
- Eureka service registration
- Centralized configuration
- AI question answering
 