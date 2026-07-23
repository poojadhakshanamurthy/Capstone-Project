# 🚁 Drone Delivery System - Microservices Based Application

## 📌 Project Overview

The **Drone Delivery System** is a microservices-based application designed to manage and automate last-mile delivery operations using drones. The system helps register drones, manage packages, calculate delivery routes, assign drones, and track delivery status efficiently.

The project follows a **Spring Boot Microservices Architecture**, where each service performs a specific business function and communicates with other services through REST APIs.

---

## 🎯 Objectives

* Manage drone registration and details.
* Handle package creation and tracking.
* Calculate optimized delivery routes.
* Assign suitable drones for deliveries.
* Monitor delivery status.
* Maintain delivery history.
* Implement API Gateway for centralized access.

---

# 🏗️ System Architecture

The project consists of the following microservices:

```
                 Client (Postman)
                       |
                       |
                API Gateway
                       |
        --------------------------------
        |              |               |
 Drone Service   Package Service   Route Service
        |
        |
 Delivery Service
```

---

# 🧩 Microservices Description

## 1. 🚁 Drone Service

**Purpose:**
Manages drone information and availability.

### Features:

* Register new drones.
* Store drone details.
* Check drone battery level.
* Validate payload capacity.
* Track current drone location.

### Drone Attributes:

| Field           | Description                    |
| --------------- | ------------------------------ |
| id              | Unique database ID             |
| droneId         | Unique drone identifier        |
| batteryLevel    | Current battery percentage     |
| payloadCapacity | Maximum weight drone can carry |
| currentLocation | Current drone location         |

### Example:

```json
{
    "id": 1,
    "droneId": "DR001",
    "batteryLevel": 80,
    "payloadCapacity": 15.0,
    "currentLocation": "Chennai"
}
```

---

# 2. 📦 Package Service

**Purpose:**
Manages package details and delivery information.

### Features:

* Create packages.
* Store package weight and destination.
* Validate package details.
* Track package status.

### Package Status:

```
CREATED
ASSIGNED
IN_TRANSIT
DELIVERED
FAILED
```

---

# 3. 🗺️ Route Service

**Purpose:**
Handles delivery route management.

### Features:

* Store delivery routes.
* Calculate distance between locations.
* Provide optimized routes.
* Check weather conditions before delivery.

---

# 4. 🚚 Delivery Service

**Purpose:**
Controls the complete delivery process.

### Features:

* Assign drones to packages.
* Communicate with Drone Service using REST API.
* Verify drone battery availability.
* Update delivery status.
* Maintain delivery history.

---

# 🛠️ Technologies Used

| Technology      | Purpose                      |
| --------------- | ---------------------------- |
| Java            | Backend Programming Language |
| Spring Boot     | Microservices Development    |
| Spring Data JPA | Database Operations          |
| REST API        | Service Communication        |
| H2 Database     | In-memory Database           |
| Maven           | Dependency Management        |
| Postman         | API Testing                  |
| IntelliJ IDEA   | Development Environment      |

---

# 📂 Project Structure

Each microservice follows the layered architecture:

```
src/main/java
│
├── controller
│     └── Handles REST API requests
│
├── service
│     └── Contains business logic
│
├── repository
│     └── Database communication layer
│
├── entity
│     └── Database models
│
├── dto
│     └── Data transfer objects
│
├── exception
│     └── Custom exception handling
│
└── config
      └── Configuration classes
```

---

# 🔗 API Endpoints

## 🚁 Drone Service

### Add Drone

```
POST /drones
```

Example Request:

```json
{
    "droneId":"DR001",
    "batteryLevel":80,
    "payloadCapacity":15,
    "currentLocation":"Chennai"
}
```

### Get Drone

```
GET /drones/{id}
```

---

## 📦 Package Service

### Create Package

```
POST /packages
```

### Get Package

```
GET /packages/{id}
```

---

## 🗺️ Route Service

### Create Route

```
POST /routes
```

### Get Route

```
GET /routes/{id}
```

---

## 🚚 Delivery Service

### Create Delivery

```
POST /deliveries
```

Example:

```json
{
    "droneId":"DR001",
    "packageId":"PKG001",
    "routeId":1
}
```

### Get Delivery

```
GET /deliveries/{id}
```

---

# 🔄 Service Communication

The Delivery Service communicates with other services using REST APIs.

Example:

```
Delivery Service
        |
        |
        ↓
 Drone Service
(Check battery and availability)
```

If the drone:

* Has low battery → Delivery rejected.
* Cannot carry package weight → Delivery rejected.
* Is unavailable → Delivery rejected.

---

# ⚙️ Database Configuration

The project uses H2 Database.

Example:

```
spring.datasource.url=jdbc:h2:mem:databaseName
spring.h2.console.enabled=true
```

H2 Console:

```
http://localhost:<port>/h2-console
```

---

# 🚪 API Gateway

The API Gateway provides a single entry point for accessing all microservices.

Example:

```
Client
  |
  |
API Gateway (Port 8082)
  |
  |------ Drone Service
  |
  |------ Package Service
  |
  |------ Route Service
  |
  |------ Delivery Service
```

---

# ▶️ How to Run the Project

### Step 1: Clone Repository

```bash
git clone <repository-url>
```

### Step 2: Open Each Service

Open the following projects separately:

```
Drone-Service
Package-Service
Route-Service
Delivery-Service
Gateway-Service
```

### Step 3: Run Applications

Start services in this order:

1. Drone Service
2. Package Service
3. Route Service
4. Delivery Service
5. API Gateway

---

# 🧪 Testing

APIs were tested using:

```
Postman
```

Testing includes:

✅ Drone Registration
✅ Package Creation
✅ Route Creation
✅ Delivery Assignment
✅ Delivery Status Updates
✅ Exception Handling

---

# 🚨 Exception Handling

The project includes custom exceptions:

* DroneNotFoundException
* PackageNotFoundException
* DeliveryNotFoundException
* LowBatteryException
* DroneNotAvailableException

These exceptions provide meaningful error responses.

---

# 🌟 Key Features

✔ Microservices Architecture
✔ REST API Communication
✔ Layered Spring Boot Design
✔ Database Integration
✔ Exception Handling
✔ Drone Validation
✔ Package Management
✔ Delivery Tracking
✔ API Gateway Integration

---

# 🔮 Future Enhancements

* Add authentication and authorization using Spring Security.
* Implement real-time drone tracking.
* Add GPS integration.
* Use cloud deployment.
* Add message queues using Kafka/RabbitMQ.
* Implement AI-based route optimization.

---

# 👩‍💻 Author

**Pooja D**

B.E - Computer Science and Engineering 

---

# 📄 License

This project is developed as an academic capstone project for learning and demonstration purposes.
