# \# Microservices 

# 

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

# Examples:

# 

# \- Customers: `/api/customers`

# \- Orders: `/api/orders`

# \- Payments: `/api/payments`

# \- AI Questions: `/api/ai/ask`

# 

# Through the API Gateway:

# 

# \- `/customer-service/api/customers`

# \- `/order-service/api/orders`

# \- `/payment-service/api/payments`

# \- `/ai-service/api/ai/ask`

# 

# \## AI Service

# 

# The AI Service uses Ollama with the Llama 3.2 model. It retrieves information from the Customer, Order, and Payment services and provides answers based on the retrieved data.

# 

# \## Testing

# 

# Postman was used to test the APIs, service communication, payment creation, API Gateway routing, and AI question-answering functionality.

