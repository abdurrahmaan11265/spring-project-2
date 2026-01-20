# Shop Backend API

A robust, personalized E-Commerce backend implementation built with **Spring Boot** and **MongoDB**. This project demonstrates a complete order-to-payment flow including product catalog management, shopping bag operations, order processing, and asynchronous payment webhook handling.

## Features

*   **Item Management (Catalog)**: Create, manage, and list items (products) with inventory tracking.
*   **Bag Management (Cart)**: Add items to a user's bag, view bag contents, and manage quantities.
*   **Purchase Processing (Orders)**: Seamless conversion of Bag to Purchase, stock validation, and total calculation.
*   **Payment System**: Mock payment integration supporting asynchronous status updates via webhooks.
*   **Embedded Database**: Runs with an in-memory MongoDB instance for zero-configuration startup.

## Technology Stack

*   **Java 17**: Core language.
*   **Spring Boot 3.2.1**: Framework for building the REST API.
*   **MongoDB**: NoSQL database for flexible data storage.
*   **Embedded MongoDB**: For easy local development and testing.
*   **Lombok**: To reduce boilerplate code.
*   **Maven**: Build automation tool.

## Project Structure (Refactored)

The project follows a domain-driven naming convention to stand out from generic e-commerce app examples:

| Standard Term | Project Term | Description |
| :--- | :--- | :--- |
| Product | **Item** | The catalogue entities available for sale. |
| Cart | **Bag** | Temporary holding area for user's desired items. |
| Order | **Purchase** | A finalized transaction logic. |
| OrderItem | **PurchaseItem** | Individual line items within a purchase. |

## API Reference

### Items (Products)
*   **Create Item**: `POST /api/items`
*   **Get All Items**: `GET /api/items`

### Bag (Shopping Cart)
*   **Add Item**: `POST /api/bags/add`
*   **Get Bag**: `GET /api/bags/{userId}`
*   **Clear Bag**: `DELETE /api/bags/{userId}/clear`

### Purchases (Orders)
*   **Create Purchase**: `POST /api/purchases`
*   **Get Purchase**: `GET /api/purchases/{purchaseId}`

### Payments
*   **Initiate Payment**: `POST /api/payments/create`
*   **Webhook Callback**: `POST /api/webhooks/payment`

## Getting Started

### Prerequisites
*   Java 17 (JDK) installed.
*   Maven installed (or use the provided wrapper/script).

### Running the Application
No external database installation is required! This project uses **embedded MongoDB**.

1.  Clone the repository.
2.  Navigate to the project directory.
3.  Run the application:
    ```bash
    mvn spring-boot:run
    ```
4.  The server will start on `http://localhost:8080`.

## Testing the Flow

You can test the full flow using **Postman** or **cURL**.

**1. Create a Product**
```bash
curl -X POST http://localhost:8080/api/items -H "Content-Type: application/json" -d '{"name": "Gaming Laptop", "price": 50000.0, "stock": 5}'
```

**2. Add to Bag**
```bash
curl -X POST http://localhost:8080/api/bags/add -H "Content-Type: application/json" -d '{"userId": "demoUser", "itemId": "<ITEM_ID>", "quantity": 1}'
```

**3. Checkout (Create Purchase)**
```bash
curl -X POST http://localhost:8080/api/purchases -H "Content-Type: application/json" -d '{"userId": "demoUser"}'
```

**4. Pay**
```bash
curl -X POST http://localhost:8080/api/payments/create -H "Content-Type: application/json" -d '{"purchaseId": "<PURCHASE_ID>", "amount": 50000.0}'
```

## Architecture

*   **Controller Layer**: Handles HTTP requests and maps them to service methods.
*   **Service Layer**: Contains business logic, validation, and transaction management.
*   **Repository Layer**: Interfaces with MongoDB using Spring Data.
*   **DTOs**: Data Transfer Objects to decouple internal models from API contracts.
