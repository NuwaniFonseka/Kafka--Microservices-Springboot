# Microservices Lab 6 - Kafka Event-Driven Architecture (KRaft)

This project matches the lab sheet requirements:

- API Gateway (`8080`)
- Order Service (`8081`) - publishes `OrderCreated` event
- Inventory Service (`8082`) - consumes event
- Billing Service (`8083`) - consumes event
- Kafka in KRaft mode using Docker Compose

## 1) Prerequisites

- Java 17+
- Maven 3.9+ (`mvn`)
- Docker Desktop

If Maven is missing on Windows, install quickly:

```powershell
winget install Apache.Maven
```

Then open a new terminal and verify:

```powershell
mvn -version
```

## 2) Start Kafka (KRaft)

From project root:

```powershell
docker compose up -d
docker ps
```

## 3) Run Services (4 terminals)

Terminal 1:

```powershell
cd order-service
mvn spring-boot:run
```

Terminal 2:

```powershell
cd inventory-service
mvn spring-boot:run
```

Terminal 3:

```powershell
cd billing-service
mvn spring-boot:run
```

Terminal 4:

```powershell
cd gateway
mvn spring-boot:run
```

## 4) Test with Postman

Request:

- Method: `POST`
- URL: `http://localhost:8080/orders`
- Body (JSON):

```json
{
  "orderId": "ORD-1001",
  "item": "Laptop",
  "quantity": 1
}
```

Expected response:

```text
Order Created & Event Published
```

Expected logs:

- `order-service`: event published
- `inventory-service`: inventory updated for `ORD-1001`
- `billing-service`: invoice generated for `ORD-1001`

## 5) Submission Evidence

Take screenshots of:

- Kafka container running (`docker ps`)
- Gateway and all 3 services started
- Postman request + successful response
- Inventory and Billing consumer logs after request

## 6) Stop Everything

```powershell
docker compose down
```
