## Ecommerce Microservices Springboot
```An e-commerce microservices with spring boot.```

#### ```Architecture: Microservices```

### Overall architecture

#### Frontend Applications
```React + TypeScript — Customer Storefront / Admin Dashboard```

#### API Gateway
```Spring Cloud Gateway — Routing, authentication boundary, rate limiting```

#### Modules:
```
1. User Service - Accounts & JWT
2. Product Service - Catalog & categories
3. Cart Service - Shopping cart
4. Order Service - Orders & checkout
5. Inventory Service - Stock & warehouses
6. Payment Service - Payments & refunds
7. Shipping Service - Delivery & tracking
8. Notification Service - Email & alerts
9. Other Services (To follow) ...
```

#### Message Broker — RabbitMQ
```Asynchronous events between services```

#### Independent MySQL Databases
```Each service owns its database and data```
