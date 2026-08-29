# Medical Shop Backend

A RESTful backend application for managing medicines and medicine categories in a medical shop.

## 🚀 Technologies Used

- Java 25
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST API
- Jakarta Validation

## ✨ Features

### Category Management
- Create category
- Get all categories
- Get category by ID
- Update category
- Delete category

### Medicine Management
- Add medicine
- Get all medicines
- Get medicine by ID
- Update medicine
- Delete medicine
- Pagination
- Search medicine by name
- Find low-stock medicines
- Find expired medicines

### Additional Features

- DTO pattern using Request and Response DTOs
- Input validation
- Global exception handling
- Resource not found handling
- Category-Medicine relationship using JPA

## 📁 Project Structure

src/main/java/com/suvham/medicalshop/

├── controller
├── service
├── repository
├── entity
├── dto
└── exception

## 🗄️ Database

Database: MySQL

Database name:

medical_shop_db

## 🔗 API Endpoints

### Categories

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/categories` | Create category |
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/{id}` | Get category by ID |
| PUT | `/api/categories/{id}` | Update category |
| DELETE | `/api/categories/{id}` | Delete category |

### Medicines

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/medicines` | Create medicine |
| GET | `/api/medicines` | Get medicines with pagination |
| GET | `/api/medicines/{id}` | Get medicine by ID |
| PUT | `/api/medicines/{id}` | Update medicine |
| DELETE | `/api/medicines/{id}` | Delete medicine |
| GET | `/api/medicines/search?name=dolo` | Search medicine |
| GET | `/api/medicines/low-stock?stock=10` | Find low-stock medicines |
| GET | `/api/medicines/expired` | Find expired medicines |

### Pagination

```text
GET /api/medicines?page=0&size=10