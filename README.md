# \# Microservices Project

# 

# \## Microservices

# 

# | Service | Port | Description |

# |---|---:|---|

# | Customer Service | 8080 | Manages customer information using MongoDB. |

# | Order Service | 8081 | Manages customer orders using MySQL. |

# | Payment Service | 8082 | Manages payments using MySQL. |

# | AI Service | 8084 | Answers questions using database information and Ollama. |

# | API Gateway | 8083 | Provides a single entry point to the services. |

# | Eureka Server | 8761 | Handles service discovery and registration. |

# | Config Server | 8888 | Provides centralized configuration. |

# 

# \## Service Communication

# 

# \- Order Service communicates with Customer Service to verify customers.

# \- Payment Service communicates with Order Service to verify orders before creating payments.

# \- API Gateway routes requests to the appropriate microservices.

# \- Eureka allows services to register and discover each other.

# \- Config Server retrieves configuration from a separate GitHub repository.

# \- AI Service retrieves customer, order, and payment information from the services and uses Ollama to answer questions based on that information.

# 

# \## API Endpoints

# 

# The services can be accessed directly through their respective ports or through the API Gateway.

# 

# \### Direct Access

# 

# \- Customers: `http://localhost:8080/api/customers`

# \- Orders: `http://localhost:8081/api/orders`

# \- Payments: `http://localhost:8082/api/payments`

# \- AI Questions: `http://localhost:8084/api/ai/ask`

# 

# \### Through the API Gateway

# 

# \- Customers: `http://localhost:8083/customer-service/api/customers`

# \- Orders: `http://localhost:8083/order-service/api/orders`

# \- Payments: `http://localhost:8083/payment-service/api/payments`

# \- AI Questions: `http://localhost:8083/ai-service/api/ai/ask`

# 

# \## AI Service

# 

# The AI Service uses Ollama with the Llama 3.2 model. It retrieves information from the Customer, Order, and Payment services and provides answers based on the retrieved data.

# 


# \## Testing

# 

# Postman was used to test the APIs, service communication, payment creation, API Gateway routing, Eureka service registration, centralized configuration, and AI question-answering functionality.

